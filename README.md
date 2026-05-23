# Programlama Dilleri Prensipleri (PDP) Dönem Ödevi
## Eşzamanlı (Concurrent) Programlama ile Producer-Consumer Problemi

Bu proje, Java dilinde çoklu iş parçacığı (multithreading) kullanılarak klasik **Üretici-Tüketici (Producer-Consumer)** probleminin eşzamanlı olarak nasıl çözüldüğünü ve farklı senkronizasyon araçlarının performans üzerindeki etkilerini incelemektedir.

### 👤 Öğrenci Bilgileri
* **Adı Soyadı:** Esma Nur Demirer
* **Öğrenci Numarası:** 1240606072

---

### 🚀 Proje Kapsamı ve Yapısı

Proje ödev belgesinde istenen tüm kriterleri tek bir kaynak dosya (`odev.pdp` / `odev.java`) içerisinde barındırmaktadır:

* **(a) Üç Farklı Eşzamanlı Çözüm:**
  * `SynchronizedBuffer`: Java'nın yerleşik monitör kilitleri (`wait()` / `notifyAll()`) ile kilit yönetimi.
  * `LockBuffer`: Esnek ve modern `ReentrantLock` ile özel bekleme odaları (`Condition`) yönetimi.
  * `SemaphoreBuffer`: İzin tabanlı `Semaphore` ve kritik bölge koruması sağlayan `mutex` yapısı.
* **(b) Race Condition Çözümü:** 
  * Birden fazla thread'in paylaşılan belleğe (`Queue`) aynı anda erişmesiyle oluşabilecek veri tutarsızlıkları, yukarıdaki 3 farklı kilit mekanizmasıyla tamamen engellenmiştir.
* **(c) Performans Karşılaştırması (Sequential vs Concurrent):**
  * Kodun içerisinde matematiksel işlemlerle ağır bir CPU yükü simüle edilmiştir. 
  * Sistem sırayla çalışan tek thread'li yapı (`Sequential`) ile kilit mekanizmalarına sahip çok thread'li yapılar (`Concurrent`) arasında süre (milisaniye) ölçümü yaparak çıktı üretir.

---

### 💻 Çalıştırma Adımları

Proje kaynak kodunu terminal veya komut satırı (CMD) üzerinden çalıştırmak için aşağıdaki adımları takip edebilirsiniz:

1. **Derleme (Compile):**
```bash
   javac odev.pdp
