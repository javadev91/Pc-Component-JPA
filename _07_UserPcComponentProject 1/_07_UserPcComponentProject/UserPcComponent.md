# User Pc Component Project 

## Proje Tanımı
* Bu projede, bir bilgisayar mağazası için bileşen yönetim sistemi geliştirmeniz istenmektedir. Sistem, kullanıcıları, kullanıcılara ait bilgisayarları ve bu bilgisayarların içindeki bileşenleri (CPU, RAM, vb.) yönetmelidir. Projede ilişkisel anotasyonlar kullanılmayacaktır.
* Aşağıda örnek olması açısından detaylandırmalar yapılmıştır.
* Kodlama yaparken aşağıdaki gereksinimlerde eksik bulduğunuz kısımlar olabilir. Kendi çözümlerinizi eklemekte ve geliştirmekte serbestsiniz.
* Projenizde RepositoryManager,ICrud kullanabilirsiniz.

### Gereksimimler
* build.gradle içine eklenmesi gereken bağımlılıklar:
```groovy 
implementation 'org.hibernate.orm:hibernate-core:6.6.13.Final'
implementation 'org.postgresql:postgresql:42.7.5'

compileOnly 'org.projectlombok:lombok:1.18.38'
annotationProcessor 'org.projectlombok:lombok:1.18.38'
```
* Database: Postgresql'de upcdb adında bir veritabanı oluşturalım.
* resources altında META-INF içinde persistence.xml açıyoruz.
* persistence-unit name: upcPU olsun.
* hbm2ddl: create mode olsun.