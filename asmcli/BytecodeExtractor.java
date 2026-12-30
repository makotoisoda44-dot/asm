import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;

/**
 * バイトコードの抽出器.<br>
 * ObjectWeb ASMを用いてバイトコードをXMLにコンバート.
 */
public class BytecodeExtractor{
	/**
	 * Main.
	 * @param arg[0]
	 * @exception Exception
	 */
	public static void main(String[] args)
	            throws Exception{
		if (2 <= args.length){
			PrintStream  out      = System.out;
			byte[]       bytecode = Files.readAllBytes(Path.of(args[0]));
			ClassReader  reader   = new ClassReader(bytecode);
			ClassVisitor visitor  = new BytecodeClassVisitor(args[1], out);

			out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
			reader.accept(visitor, ClassReader.EXPAND_FRAMES);
		}else{
			System.err.println("使い方: バイトコード、XML名前空間を指定してください.");
			System.err.println("ex. java BytecodeExtractor MyClass.class http://foo");
		}
	}
}