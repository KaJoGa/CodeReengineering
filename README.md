# Code Smells Refactoring

Repository ini berisi hasil analisis dan refactoring untuk tugas Code Reengineering

Sumber kode latihan berasal dari repository:
https://github.com/Codesai/code-smells-refactoring-training-java

## Fokus Refactoring

Refactoring difokuskan pada tiga modul utama:

1. `01-refactoring-smelly-mars-rover`
   - Mengurangi primitive obsession pada representasi arah.
   - Memindahkan logika rotasi dan pergerakan ke `Direction`.
   - Membuat `Rover` lebih fokus pada penerimaan command.

2. `02-refactoring-video-store`
   - Memisahkan perhitungan harga dari `Customer.statement()`.
   - Memindahkan variasi harga ke hierarchy `Price`.
   - Mengurangi switch statement dan feature envy.

3. `03-refactoring-to-hexagonal-architecture`
   - Memisahkan pembacaan data employee dan pengiriman email dari
     `BirthdayService`.
   - Menambahkan `EmployeeRepository` dan `EmailService`.
   - Membuat alur use case lebih mudah diuji dengan dependency injection.

## Modul Referensi

`04-refactoring-to-hexagonal-architecture-2` tidak dihitung sebagai objek
refactoring utama. Modul ini digunakan sebagai referensi dari repository asli
untuk memahami bentuk hexagonal architecture yang lebih lengkap.