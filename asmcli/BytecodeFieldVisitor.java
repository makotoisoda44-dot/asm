import java.io.PrintStream;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.TypePath;

/**
 * フィールドビジター.
 */
public class BytecodeFieldVisitor
     extends FieldVisitor{
	/** 出力ストリーム. */
	private final PrintStream out_;

	/**
	 * コンストラクタ.
	 * @param out 出力ストリーム
	 */
	public BytecodeFieldVisitor(PrintStream out){
		super(Opcodes.ASM9);
		out_ = out;
	}

	/**
	 * Visits an annotation of the field.
	 * @param descriptor 記述子
	 * @param visible    可視性
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitAnnotation(String descriptor, boolean visible){
		out_.println("<annotation>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<visible>" + visible + "</visible>");

		return new BytecodeAnnotationVisitor(out_);
	}

	/**
	 * Visits a non standard attribute of the field.
	 * @param attribute 属性
	 */
	public void visitAttribute(Attribute attribute){
		out_.println("<attribute>" + attribute + "</attribute>");
	}

	/**
	 * Visits an annotation on the type of the field.
	 * @param typeRef    型参照
	 * @param typePath   型パス or null
	 * @param descriptor 記述子
	 * @param visible    可視性
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible){
		out_.println("<typeAnnotation>");
		out_.println("<typeRef>" + typeRef + "</typeRef>");
		if (typePath != null){
			out_.println("<typePath>" + typePath + "</typePath>");
		}
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<visible>" + visible + "</visible>");
		out_.println("</typeAnnotation>");

		return new BytecodeAnnotationVisitor(out_);
	}

	/**
	 * Visits the end of the field.
	 */
	public void visitEnd(){
		out_.println("</field>");
	}
}