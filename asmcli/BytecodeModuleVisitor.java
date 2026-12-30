import java.io.PrintStream;
import java.util.Arrays;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ModuleVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.TypePath;

/**
 * モジュールビジター.
 */
public class BytecodeModuleVisitor
     extends ModuleVisitor{
	/** 出力ストリーム. */
	private final PrintStream out_;

	/**
	 * コンストラクタ.
	 * @param out 出力ストリーム
	 */
	public BytecodeModuleVisitor(PrintStream out){
		super(Opcodes.ASM9);
		out_ = out;
	}

	/**
	 * Visits an exported package of the current module.
	 * @param packaze パッケージ
	 * @param access  アクセス
	 * @param modules モジュール or null
	 */
	public void visitExport(String packaze, int access, String... modules){
		out_.println("<export>");
		out_.println("<package>" + packaze + "</package>");
		out_.println("<access>" + access + "</access>");
		if (modules != null){
			Arrays.stream(modules)
			      .forEach(i-> out_.println("<moduleName>" + i + "</moduleName>"));
		}
		out_.println("</export>");
	}

	/**
	 * Visits the main class of the current module.
	 */
	public void visitMainClass(String mainClass){
		out_.println("<mainClass>" + mainClass + "</mainClass>");
	}

	/**
	 * Visits an open package of the current module.
	 * @param packaze パッケージ
	 * @param access  アクセス
	 * @param modules モジュール名 or null
	 */
	public void visitOpen(String packaze, int access, String... modules){
		out_.println("<open>");
		out_.println("<package>" + packaze + "</package>");
		out_.println("<access>" + access + "</access>");
		if (modules != null){
			Arrays.stream(modules)
			      .forEach(i-> out_.println("<moduleName>" + i + "</moduleName>"));
		}
		out_.println("</open>");
	}

	/**
	 * Visits a package of the current module.
	 * @param packaze パッケージ
	 */
	public void visitPackage(String packaze){
		out_.println("<package>" + packaze + "</package>");
	}

	/**
	 * Visits an implementation of a service.
	 * @param service   サービス
	 * @param providers プロバイダ
	 */
	public void visitProvide(String service, String... providers){
		out_.println("<provide>");
		out_.println("<service>" + service + "</service>");
		if (providers != null){
			Arrays.stream(providers)
			      .forEach(i-> out_.println("<provider>" + i + "</provider>"));
		}
		out_.println("</provide>");
	}

	/**
	 * Visits a dependence of the current module.
	 * @param module  モジュール名
	 * @param access  アクセス
	 * @param version バージョン
	 */
	public void visitRequire(String module, int access, String version){
		out_.println("<require>");
		out_.println("<moduleName>" + module + "</moduleName>");
		out_.println("<access>" + access + "</access>");
		if (version != null){
			out_.println("<version>" + version + "</version>");
		}
		out_.println("</require>");
	}

	/**
	 * Visits a service used by the current module.
	 * @param service サービス
	 */
	public void visitUse(String service){
		out_.println("<use>" + service + "</use>");
	}

	/**
	 * Visits the end of the field.
	 */
	public void visitEnd(){
		out_.println("</module>");
	}
}