![ApplyTrack — İş ve staj başvuru takibi](assets/banner.svg)

[English](README.en.md) · [Canlı demo](https://apply-track-eight.vercel.app)

![Java 21](https://img.shields.io/badge/Java-21-4b5563?style=flat)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=flat&logo=springboot&logoColor=white)
![Next.js](https://img.shields.io/badge/Next.js-16-111827?style=flat&logo=nextdotjs&logoColor=white)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat&logo=typescript&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat&logo=postgresql&logoColor=white)

# ApplyTrack

Staj ararken farklı şirketlere yaptığım başvuruları takip etme ihtiyacından doğan bir web uygulaması. Başvuru bilgilerini, durum değişikliklerini ve mülakatları tek bir çalışma alanında topluyor.

Bu depo projenin tanıtımını, gerçek arayüz görüntülerini ve seçilmiş kod kesitlerini içerir. Tam kaynak kod ayrı bir private depoda tutulmaktadır.

## Özellikler

- Hesap oluşturma, giriş ve kullanıcıya ait çalışma alanı.
- İş/staj başvurusu ekleme, düzenleme, silme; şirket veya pozisyona göre arama ve filtreleme.
- Başvuru durumunu değiştirme ve süreç geçmişini görüntüleme.
- Mülakat planlama; yaklaşan ve geçmiş mülakatları listeleme.
- Tarih aralığına göre başvuru toplamları, aylık hareketlilik ve durum dağılımları.

**Demo:** [apply-track-eight.vercel.app](https://apply-track-eight.vercel.app). Ücretsiz backend ilk istekte yeniden başlatılabilir; açılış birkaç dakika sürebilir. Kesintisiz erişim garantisi sunulmaz.

## Ekranlar

Proje sahibinin sağladığı gerçek uygulama ekranlarıdır. Hesap adı, kişisel başvuru ayrıntıları ve notlar gizlenmiştir; temsili arayüz üretilmemiştir. Görseller, çekildikleri sürümü yansıtır.

### Giriş
![ApplyTrack giriş ekranı](assets/screenshots/01-login.png)

### Genel bakış
![Başvuru istatistikleri ve süreç dağılımı](assets/screenshots/02-dashboard.png)

### Başvuru detayı
![Başvuru bilgileri, süreç geçmişi ve mülakat planlama](assets/screenshots/03-application-detail.png)

## Teknik yapı

Backend, özelliklere göre paketlenmiş bir **modüler monolit**: kimlik doğrulama, başvurular, mülakatlar ve dashboard. Frontend, Next.js App Router kullanır. Tarayıcı istekleri Next.js BFF katmanından Spring Boot API'sine iletilir.

```mermaid
flowchart LR
    U[Tarayıcı] --> N[Next.js / BFF · Vercel]
    N --> A[Spring Boot API · Render]
    A --> D[(PostgreSQL · Supabase)]
```

| Katman | Tercihler |
|---|---|
| Backend | Java 21, Spring Boot, Spring Security, Spring Data JPA |
| Frontend | Next.js, React, TypeScript, Tailwind CSS |
| Veri | PostgreSQL, Flyway migration dosyaları |
| Test / CI | JUnit, PostgreSQL entegrasyon testleri, Testcontainers, Playwright, axe-core, GitHub Actions |
| Paketleme | Maven ve Docker |

### Uygulama kararları

- API sorguları kullanıcı kimliğiyle sınırlandırılır; başka kullanıcıya ait kayıt döndürülmez.
- Başvuru güncellemelerinde sürüm kontrolü kullanılır. Durum değişikliği ile geçmiş kaydı aynı transaction içinde işlenir.
- Backend RS256 JWT doğrular. BFF, erişim token'ını tarayıcı JavaScript'ine vermeden HttpOnly cookie içinde taşır; yazma isteklerinde origin ve CSRF kontrolü uygular.
- Flyway şemayı sürümler; Hibernate şema doğrulaması yapar. Veritabanı constraint ve indeksleri ilişkileri ve listelemeyi destekler.
- GitHub Actions; backend testlerini, frontend kontrollerini, tarayıcı testlerini ve Docker doğrulamalarını çalıştırır. Ana depodaki son incelenen çalışma başarılıdır. Bu Showcase deposu uygulamayı derlemez.

## Koddan kısa kesitler

[code-samples/](code-samples/README.md) içinde dört örnek yer alır: sahiplik kontrolüyle atomik durum güncelleme, BFF CSRF doğrulaması, PostgreSQL şeması ve geçmiş mülakat izolasyon testi. Kesitler tam kaynak dosyalar değildir; uyarlamalar örneklerin açıklamasında belirtilmiştir.

## Kapsam

Bu bir portföy/demo projesidir. Tam kaynak kod, dağıtım yapılandırmaları, kimlik bilgileri ve veritabanı içerikleri bu depoya dahil değildir. Ekran görüntüleri yalnızca özel bilgileri gizlemek için düzenlenmiştir.
