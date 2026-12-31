# asmcli
## 概要
- [ObjectWeb ASM](https://asm.ow2.io/)を用いたJavaバイトコードのパーサです。
- ASMのJava APIで読み取った情報をXMLファイルとして出力します。
- XMLファイルの文法はEcore(Eclipseで用いられるスキーマ言語)で定義します。
## ビルド手順
- ObjectWebのサイトからasm-9.11.1.jar(バージョンは執筆時点)をダウンロードしてasmcliに格納します。
- 以下のようにすると```asmcli.jar```が生成されます。
- 実行結果のXMLファイルの文法は```bytecode.g4.ecore```で定義しています。
```
cd asmcli
./build
```
## 使い方
- バイトコード、XML名前空間を指定して実行してください。
- 標準出力するのでリダイレクトで保存してください。
```
java -jar asmcli.jar MyClass.class http://foo > MyClass.class.xml
```
