# ソースファイルをコンパイル
javac -cp asm-9.11.1.jar BytecodeAnnotationVisitor.java BytecodeClassVisitor.java BytecodeExtractor.java BytecodeFieldVisitor.java BytecodeMethodVisitor.java BytecodeModuleVisitor.java BytecodeRecordComponentVisitor.java

# クラスファイルをアーカイブ
# リダイレクトのエンコーディングをASCIIからShift_JIS(default)に変更
$PSDefaultParameterValues['*:Encoding'] = 'default'
echo "Main-Class: BytecodeExtractor" > BytecodeExtractor.MF
echo "Class-Path: " >> BytecodeExtractor.MF
echo " asm-9.11.1.jar " >> BytecodeExtractor.MF
jar cfm asmcli.jar BytecodeExtractor.MF BytecodeAnnotationVisitor.class BytecodeClassVisitor.class BytecodeExtractor.class BytecodeFieldVisitor.class BytecodeMethodVisitor.class BytecodeModuleVisitor.class BytecodeRecordComponentVisitor.class

# 不要なファイルを削除
rm *.class
rm BytecodeExtractor.MF
