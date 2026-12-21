# 作業Issue別のJUnit実行対象

テストクラスは対象Javaクラスごとにまとめ、サブIssueの実行ケースだけをJUnitのタグで指定します。

通常の `mvn test` は既存の回帰テストを実行します。追加機能テストを実行するときは、例：`mvn test -Dgroups=I01 -Dtest.excludedGroups=`。

## I01

- `SensorDataFilterTest.java`：FIL-01
- `SensorDataFilterTest.java`：FIL-02
- `AbstractSensorDataRepositoryTest.java`：SR-01
- `AbstractSensorDataRepositoryTest.java`：SR-02
- `AbstractSensorDataRepositoryTest.java`：SR-03
- `AbstractSensorDataRepositoryTest.java`：SR-04
- `AbstractSensorDataRepositoryTest.java`：SR-05
- `AbstractSensorDataRepositoryTest.java`：SR-06
- `AbstractSensorDataRepositoryTest.java`：SR-07
- `AbstractSensorDataRepositoryTest.java`：SR-08
- `AbstractSensorDataRepositoryTest.java`：SR-09
- `AbstractSensorDataRepositoryTest.java`：SR-10
- `AbstractSensorDataRepositoryTest.java`：SR-11
- `AbstractSensorDataRepositoryTest.java`：SR-12
- `AbstractSensorDataRepositoryTest.java`：SR-13
- `AbstractSensorDataRepositoryTest.java`：SR-14
- `JdbcSensorDataRepositoryTest.java`：JSR-01
- `JdbcSensorDataRepositoryTest.java`：JSR-02
- `JdbcSensorDataRepositoryTest.java`：JSR-03
- `JdbcSensorDataRepositoryTest.java`：JSR-04
- `JdbcSensorDataRepositoryTest.java`：JSR-05
- `JdbcSensorDataRepositoryTest.java`：JSR-06
- `JdbcSensorDataRepositoryTest.java`：JSR-07
- `JdbcSensorDataRepositoryTest.java`：JSR-11
- `JdbcSensorDataRepositoryTest.java`：JSR-12
- `JdbcSensorDataRepositoryTest.java`：JSR-13
- `SensorResourceTest.java`：SRS-01
- `SensorResourceTest.java`：SRS-02
- `SensorResourceTest.java`：SRS-03
- `SensorResourceTest.java`：SRS-04
- `SensorResourceTest.java`：SRS-05
- `SensorResourceTest.java`：SRS-06
- `SensorDataServiceTest.java`：SDS-01
- `SensorDataServiceTest.java`：SDS-02
- `SensorDataServiceTest.java`：SDS-03
- `SensorDataServiceTest.java`：SDS-04
- `SensorDataServiceTest.java`：SDS-05

## I02

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I03

- `SensorDataFilterTest.java`：FIL-03
- `SensorDataFilterTest.java`：FIL-04
- `SensorDataFilterTest.java`：FIL-05
- `JdbcSensorDataRepositoryTest.java`：JSR-08
- `SensorResourceTest.java`：SRS-07
- `SensorResourceTest.java`：SRS-08
- `SensorResourceTest.java`：SRS-09
- `SensorResourceTest.java`：SRS-10
- `SensorResourceTest.java`：SRS-11
- `SensorResourceTest.java`：SRS-12
- `SensorResourceTest.java`：SRS-13

## I04

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。


## I05

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I06

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I07

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I08

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I09

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I10

- `AbstractDeviceRepositoryTest.java`：ADR-01
- `AbstractDeviceRepositoryTest.java`：ADR-02
- `AbstractDeviceRepositoryTest.java`：ADR-03
- `AbstractDeviceRepositoryTest.java`：ADR-11
- `JdbcDeviceRepositoryTest.java`：JDR-01
- `JdbcDeviceRepositoryTest.java`：JDR-02
- `JdbcDeviceRepositoryTest.java`：JDR-03
- `JdbcDeviceRepositoryTest.java`：JDR-04
- `JdbcDeviceRepositoryTest.java`：JDR-05
- `JdbcDeviceRepositoryTest.java`：JDR-06
- `JdbcDeviceRepositoryTest.java`：JDR-15
- `JdbcDeviceRepositoryTest.java`：JDR-16
- `RepositoryProducerTest.java`：PRD-02
- `DeviceResourceTest.java`：DRS-01
- `DeviceResourceTest.java`：DRS-02
- `DeviceResourceTest.java`：DRS-03
- `DeviceResourceTest.java`：DRS-12
- `GlobalExceptionMappersTest.java`：ERR-01
- `GlobalExceptionMappersTest.java`：ERR-02
- `GlobalExceptionMappersTest.java`：ERR-03
- `DeviceServiceTest.java`：DSV-01
- `DeviceServiceTest.java`：DSV-02
- `DeviceServiceTest.java`：DSV-03
- `DeviceServiceTest.java`：DSV-04
- `DeviceServiceTest.java`：DSV-05
- `DeviceServiceTest.java`：DSV-06
- `DeviceServiceTest.java`：DSV-07
- `DeviceServiceTest.java`：DSV-22

## I11

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I12

- `DeviceResourceTest.java`：DRS-04
- `DeviceResourceTest.java`：DRS-05
- `DeviceServiceTest.java`：DSV-08
- `DeviceServiceTest.java`：DSV-09

## I13

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I14

- `AbstractDeviceRepositoryTest.java`：ADR-04
- `JdbcDeviceRepositoryTest.java`：JDR-07
- `DeviceResourceTest.java`：DRS-06
- `DeviceResourceTest.java`：DRS-07
- `DeviceServiceTest.java`：DSV-10
- `DeviceServiceTest.java`：DSV-11
- `DeviceServiceTest.java`：DSV-12
- `DeviceServiceTest.java`：DSV-13

## I15

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I16

- `AbstractDeviceRepositoryTest.java`：ADR-05
- `JdbcDeviceRepositoryTest.java`：JDR-08
- `JdbcDeviceRepositoryTest.java`：JDR-09
- `DeviceResourceTest.java`：DRS-08
- `DeviceServiceTest.java`：DSV-14

## I17

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I18

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I19

- `AbstractDeviceRepositoryTest.java`：ADR-06
- `AbstractDeviceRepositoryTest.java`：ADR-07
- `AbstractDeviceRepositoryTest.java`：ADR-08
- `AbstractDeviceRepositoryTest.java`：ADR-09
- `AbstractDeviceRepositoryTest.java`：ADR-10
- `JdbcDeviceRepositoryTest.java`：JDR-10
- `JdbcDeviceRepositoryTest.java`：JDR-11
- `JdbcDeviceRepositoryTest.java`：JDR-12
- `JdbcDeviceRepositoryTest.java`：JDR-13
- `JdbcDeviceRepositoryTest.java`：JDR-14
- `DeviceResourceTest.java`：DRS-09
- `DeviceResourceTest.java`：DRS-10
- `DeviceResourceTest.java`：DRS-11
- `DeviceServiceTest.java`：DSV-15
- `DeviceServiceTest.java`：DSV-16
- `DeviceServiceTest.java`：DSV-17
- `DeviceServiceTest.java`：DSV-18
- `DeviceServiceTest.java`：DSV-19
- `DeviceServiceTest.java`：DSV-20
- `DeviceServiceTest.java`：DSV-21

## I20

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。

## I21

- `SensorDataFilterTest.java`：FIL-06
- `SensorDataFilterTest.java`：FIL-07
- `AbstractSensorDataRepositoryTest.java`：SR-15
- `JdbcSensorDataRepositoryTest.java`：JSR-09
- `JdbcSensorDataRepositoryTest.java`：JSR-10
- `JdbcSensorDataRepositoryTest.java`：JSR-14
- `SensorResourceTest.java`：SRS-14
- `SensorResourceTest.java`：SRS-15
- `SensorResourceTest.java`：SRS-16
- `SensorResourceTest.java`：SRS-17
- `SensorResourceTest.java`：SRS-18
- `SensorDataServiceTest.java`：SDS-06

## I22

- Javaの単体テスト対象なし。ブラウザ・Oracle・結合試験のテスト仕様書に従って確認します。
