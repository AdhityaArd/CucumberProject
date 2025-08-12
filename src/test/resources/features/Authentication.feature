Feature: Authentication Feature
  Scenario Outline: Negative Sign In eCommerce
    Given pengguna masuk ke halaman login.
    When pengguna memasukkan username "<username>".
    And pengguna memasukkan password "<password>".
    And pengguna menekan tombol login.
    Then pengguna akan melihat pesan kesalahan "<message>".

    Examples:
      | username      | password       | message |
      | jonosebastian | secret_sauce   | Epic sadface: Username and password do not match any user in this service |
      | standard_user | wrong_password | Epic sadface: Username and password do not match any user in this service |
      | standard_user |                | Epic sadface: Password is required                                        |
      |               | secret_sauce   | Epic sadface: Username is required                                        |

    Scenario Outline: Positive Sign In eCommerce
      Given saat menguji test positive, pengguna masuk ke halaman login.
      When pengguna melakukan login dengan username "<username>" dan password "<password>" yang valid.
      Then pengguna akan dibawa ke halaman inventory dengan url "<url>" untuk memeriksa hasil test.

    Examples:
      | username      | password       | url |
      | standard_user | secret_sauce   | https://www.saucedemo.com/v1/inventory.html |
      | problem_user  | secret_sauce   | https://www.saucedemo.com/v1/inventory.html |
