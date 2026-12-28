"""
portfolio_manager.py
Profesyonel Portföy Yönetimi (Kimlik, Strateji, Skor, Risk, Ağırlık)
1. Orta ve Uzun vadeli tavsiyelerden oluşan portföyü JSON formatında kaydeder,
2. Önceki portföy ile karşılaştırır (ilk_eklenme_tarihi korur),
3. Değişim raporunu ve AI için detaylı portföy özetini üretir.

NOT: Bu portföy orta vadeli (1-6 ay) yatırım stratejisi için tasarlanmıştır.
Günlük piyasa dalgalanmalarına karşı dirençli olup, sık sık değişmemelidir.
Temel analiz ve uzun vadeli trendlere öncelik verir.
"""

import json
import os
import datetime
import pandas as pd
import numpy as np

PORTFOLIO_FILE = "bist_tavsiye_portfoy.json"
BUDGET = 100000  # 100.000 TL Varsayılan Bütçe

def should_run_new_analysis():
    """
    Orta vadeli model için günlük analiz kontrolü.
    Aynı gün içinde birden fazla analiz yapılmasını önler.
    
    Returns:
        bool: True ise yeni analiz yapılmalı, False ise mevcut analizi kullan
    """
    if not os.path.exists(PORTFOLIO_FILE):
        print("[PORTFOLYO] İlk kez analiz yapılacak.")
        return True
    
    try:
        with open(PORTFOLIO_FILE, "r", encoding="utf-8") as f:
            data = json.load(f)
        
        son_tarih_str = data.get("tarih")
        if not son_tarih_str:
            print("[PORTFOLYO] Tarih bilgisi bulunamadı, yeni analiz yapılacak.")
            return True
        
        # Son analiz tarihini parse et
        son_tarih = datetime.datetime.strptime(son_tarih_str, "%Y-%m-%d %H:%M")
        bugun = datetime.datetime.now()
        
        # Aynı gün içinde mi kontrol et
        if son_tarih.date() == bugun.date():
            print(f"[PORTFOLYO] Bugün zaten analiz yapıldı ({son_tarih_str}). Mevcut analizi kullanılıyor.")
            return False
        else:
            print(f"[PORTFOLYO] Son analiz {son_tarih_str} tarihinde yapıldı. Yeni analiz yapılacak.")
            return True
            
    except Exception as e:
        print(f"[PORTFOLYO] Tarih kontrolü hatası: {e}. Yeni analiz yapılacak.")
        return True

def get_last_portfolio():
    """
    Son kaydedilmiş portföyü döndürür.
    
    Returns:
        dict: Portföy verisi veya None
    """
    if not os.path.exists(PORTFOLIO_FILE):
        return None
    
    try:
        with open(PORTFOLIO_FILE, "r", encoding="utf-8") as f:
            return json.load(f)
    except Exception as e:
        print(f"[PORTFOLYO] Portföy yükleme hatası: {e}")
        return None

def _build_professional_portfolio(trading_signals, rapor_df):
    """
    Sinyallerden ve ana analiz datafrainden profesyonel portföy kurar.
    Vade: Orta ve Uzun vadeli 'AL' tavsiyelerini kapsar.
    """
    al_kararlar = {"GÜÇLÜ AL 🟢", "AL 🟢"}
    portfolio = {}

    # Orta ve Uzun Vade sinyallerini birleştir
    for vade_key in ("orta", "uzun"):
        for item in trading_signals.get(vade_key, []):
            karar = item.get("Karar", "")
            hisse = item.get("Hisse", "")
            
            if any(k in karar for k in al_kararlar) and hisse:
                # Ana rapor df'den detaylı metrikleri çek (Emoji ve ek metinleri temizleyerek eşle)
                clean_df = rapor_df.copy()
                clean_df['Hisse_Clean'] = clean_df['Hisse'].str.split(' ').str[0]
                stock_data = clean_df[clean_df['Hisse_Clean'] == hisse]
                if stock_data.empty: continue
                row = stock_data.iloc[0]

                if hisse not in portfolio:
                    fiyat = float(row.get('Son Fiyat', 0))
                    hedef = float(row.get('Kar Alma (₺)', 0))
                    stop  = float(row.get('Stop-Loss (₺)', 0))
                    agirlik = float(row.get('Önerilen Ağırlık (%)', 10.0))
                    
                    lot_sayisi = int((BUDGET * (agirlik / 100)) / fiyat) if fiyat > 0 and not pd.isna(agirlik) and not pd.isna(fiyat) else 0
                    if lot_sayisi == 0:
                        continue

                    # 1. Kimlik
                    portfolio[hisse] = {
                        "Hisse": hisse,
                        "Şirket Adı": hisse, # Ticker ismiyle aynı (İsim listesi yoksa)
                        "Sektör": str(row.get('Sektör', '-')),
                        "Vade": f"{vade_key.capitalize()} Vade",
                        
                        # 2. İşlem Stratejisi
                        "Güncel Fiyat": fiyat,
                        "Alım Bölgesi": f"{(fiyat * 0.985):.2f} - {(fiyat * 1.015):.2f}",
                        "Hedef Fiyat": hedef,
                        "Stop-Loss (₺)": stop,
                        "Potansiyel Getiri (%)": round(((hedef / fiyat - 1) * 100), 2) if fiyat > 0 else 0,
                        
                        # 3. Skorlama
                        "Teknik Skor": float(row.get('Teknik_Skor', 0)),
                        "Temel Skor": float(row.get('Temel_Skor', 0)),
                        "Hacim Onayı": str(row.get('Hacim Uyarısı', 'Normal')),
                        
                        # 4. Risk Metrikleri
                        "Beta": float(row.get('Beta', 1.0)),
                        "VaR (%95)": float(row.get('VaR (%95)', 0)),
                        "Sharpe Oranı": float(row.get('Sharpe Oranı', 0)),
                        
                        # 5. Portföy Ağırlığı
                        "Önerilen Ağırlık (%)": agirlik,
                        "Lot Sayısı": lot_sayisi,
                        
                        "ilk_eklenme_tarihi": datetime.datetime.now().strftime("%Y-%m-%d"),
                        "Toplam Puan": float(row.get('Toplam_Skor', 0))
                    }
                else:
                    # Zaten varsa (hem orta hem uzun vaddeyse), vadeyi güncelle ve en yüksek puanı al
                    portfolio[hisse]["Vade"] = "Orta & Uzun Vade"
                    portfolio[hisse]["Toplam Puan"] = max(portfolio[hisse]["Toplam Puan"], float(row.get('Toplam_Skor', 0)))

    # Puanlara göre sırala ve maksimum 20 hisse ile sınırla
    sorted_portfolio = sorted(portfolio.values(), key=lambda x: x.get("Toplam Puan", 0), reverse=True)
    return sorted_portfolio[:20]

def save_portfolio(trading_signals, rapor_df, filename=PORTFOLIO_FILE):
    """Yeni portföyü JSON'a kaydeder. Önceki portföyu 'onceki' anahtarıyla saklar."""
    yeni_liste = _build_professional_portfolio(trading_signals, rapor_df)

    # Eski portföyü yükle (Tarih koruması için)
    eski_data = {}
    if os.path.exists(filename):
        try:
            with open(filename, "r", encoding="utf-8") as f:
                data = json.load(f)
                # Hisse bazlı bir sözlük oluştur
                eski_data = {h["Hisse"]: h for h in data.get("portfoy", [])}
        except: pass

    # Tarih Koruması: Eğer hisse eskiden varsa, ilk_eklenme_tarihi'ni koru
    for h in yeni_liste:
        hisse_kodu = h["Hisse"]
        if hisse_kodu in eski_data:
            h["ilk_eklenme_tarihi"] = eski_data[hisse_kodu].get("ilk_eklenme_tarihi", h["ilk_eklenme_tarihi"])

    onceki_portfoy = list(eski_data.values())
    yeni_kayit = {
        "tarih": datetime.datetime.now().strftime("%Y-%m-%d %H:%M"),
        "portfoy": yeni_liste,
        "onceki_portfoy": onceki_portfoy,
        "onceki_tarih": _get_prev_date(filename),
    }

    with open(filename, "w", encoding="utf-8") as f:
        json.dump(yeni_kayit, f, ensure_ascii=False, indent=2, default=str)

    return yeni_kayit

def _get_prev_date(filename):
    if not os.path.exists(filename): return None
    try:
        with open(filename, "r", encoding="utf-8") as f:
            data = json.load(f)
        return data.get("tarih")
    except: return None

def build_comparison_report(portfolio_data):
    """
    Eski ve yeni portföy arasındaki değişim raporunu dict olarak döndürür.
    """
    if not portfolio_data: return {}

    yeni = {h["Hisse"]: h for h in portfolio_data.get("portfoy", [])}
    eski = {h["Hisse"]: h for h in portfolio_data.get("onceki_portfoy", [])}

    girenler = [h for h in yeni if h not in eski]
    cikanlar = [h for h in eski if h not in yeni]
    kalanlar = [h for h in yeni if h in eski]
    degi_senler = []

    for h in kalanlar:
        old_p = eski[h].get("Toplam Puan", 0)
        new_p = yeni[h].get("Toplam Puan", 0)
        old_f = eski[h].get("Güncel Fiyat", 0)
        new_f = yeni[h].get("Güncel Fiyat", 0)

        fiyat_degisim = None
        if old_f and new_f:
            fiyat_degisim = round(((new_f - old_f) / old_f) * 100, 2)

        degi_senler.append({
            "Hisse": h,
            "Eski Puan": old_p,
            "Yeni Puan": new_p,
            "Puan Değişimi": round(new_p - old_p, 2),
            "Fiyat Değişimi (%)": fiyat_degisim,
            "ilk_eklenme_tarihi": yeni[h].get("ilk_eklenme_tarihi")
        })

    return {
        "yeni_tarih": portfolio_data.get("tarih"),
        "onceki_tarih": portfolio_data.get("onceki_tarih"),
        "girenler": [yeni[h] for h in girenler],
        "cikanlar": [eski[h] for h in cikanlar],
        "kalanlar": degi_senler,
        "portfoy": list(yeni.values()),
    }
