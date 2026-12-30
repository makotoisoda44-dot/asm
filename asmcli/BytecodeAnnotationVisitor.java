import java.io.PrintStream;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Opcodes;

/**
 * アノテーションビジター.
 */
public class BytecodeAnnotationVisitor
     extends AnnotationVisitor{
	/** 出力ストリーム. */
	private final PrintStream out_;

	/**
	 * コンストラクタ.
	 * @param out 出力ストリーム
	 */
	public BytecodeAnnotationVisitor(PrintStream out){
		super(Opcodes.ASM9);
		out_ = out;
	}

	/**
	 * Visits a primitive value of the annotation.
	 * @param name  タグ名
	 * @param value 値
	 */
	public void visit(String name, Object value){
		out_.println("<body>");
		out_.println("<name>" + name + "</name>");
		out_.println("<value>" + value + "</value>");
		out_.println("</body>");
	}

	/**
	 * Visits a nested annotation value of the annotation.
	 * @param name       タグ名
	 * @param descriptor 記述子
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitAnnotation(String name, String descriptor){
		out_.println("<annotation>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");

		return new BytecodeAnnotationVisitor(out_);
	}

	/**
	 * Visits an array value of the annotation.
	 * @param name 配列名
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitArray(String name){
		out_.println("<array>" + name + "</array>");

		return null;
	}

	/**
	 * Visits an enumeration value of the annotation.
	 * @param name       列挙名
	 * @param descriptor 記述子
	 * @param value      列挙値
	 */
	public void visitEnum(String name, String descriptor, String value){
		out_.println("<enum>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<value>" + value + "</value>");
		out_.println("</enum>");
	}

	/**
	 * Visits the end of the field.
	 */
	public void visitEnd(){
		out_.println("</annotation>");
	}
}