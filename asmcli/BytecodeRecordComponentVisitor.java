import java.io.PrintStream;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.RecordComponentVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.TypePath;

/**
 * レコードコンポーネントビジター.
 */
public class BytecodeRecordComponentVisitor
     extends RecordComponentVisitor{
	/** 出力ストリーム. */
	private final PrintStream out_;

	/**
	 * コンストラクタ.
	 * @param out 出力ストリーム
	 */
	public BytecodeRecordComponentVisitor(PrintStream out){
		super(Opcodes.ASM9);
		out_ = out;
	}

	/**
	 * Visits an annotation of the record component.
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
	 * Visits an annotation on a type in the record component signature.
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

		return null;
	}

	/**
	 * Visits the end of the field.
	 */
	public void visitEnd(){
		out_.println("</RecordComponent>");
	}
}