Feature: Inventory feature
  Scenario: product display scenario
    Given pengguna masuk halaman login.
    When menghitung banyaknya jumlah inventaris barang.
    Then produk harus berjumlah 6 di halaman tersebut.

  Scenario: Sorting produk
    Given di produk display scenario, pengguna wajib melakukan login.
    When mensorting produk berdasarkan "az".
    Then produk harus sudah diurutkan berdasarkan jenis sorting.