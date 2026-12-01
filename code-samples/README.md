# Kod kesitleri / Code excerpts

Dört dosya mevcut uygulamadan seçilen kısa inceleme örnekleridir. Tek başlarına derlenebilir veya çalıştırılabilir bir proje oluşturmazlar. Tüm kaynak kod, bağımlılıklar ve özel yapılandırmalar dahil edilmemiştir.

| Dosya | Gösterdiği karar | Kapsam |
|---|---|---|
| [01-owner-scoped-status.java](01-owner-scoped-status.java) | Kullanıcıya ait kayıt kontrolü, sürüm kontrolü, atomik durum/geçmiş yazımı | İki metot; sınıf, import ve `checkVersion` yardımcısı çıkarıldı. |
| [02-csrf-validation.ts](02-csrf-validation.ts) | Tam origin eşleşmesi ve sabit uzunluklu CSRF karşılaştırması | Gerçek helper, okunabilirlik için satırlara bölündü. Tek başına tüm CSRF akışı değildir. |
| [03-interview-schema.sql](03-interview-schema.sql) | Foreign key, süre/tür kısıtları, zaman indeksi | V3 migration kesiti; başvuru tablosu ve migration şema bağlamı dahil değil. |
| [04-owner-isolation-test.java](04-owner-isolation-test.java) | Kullanıcı izolasyonu, geçmiş zaman sınırı ve sıralama | Mevcut PostgreSQL entegrasyon testinden kısaltıldı; yardımcılar ve ikinci sayfa assertion'ları çıkarıldı. |

**English:** Selected application excerpts, not a runnable project. The service omits its class, imports and version-check helper; the CSRF helper is reformatted; the SQL relies on the original migration context; the integration test is shortened and omits fixture helpers and second-page assertions. No production configuration or account information is included.
