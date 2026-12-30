import java.io.PrintStream;
import java.util.Arrays;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.TypePath;

/**
 * メソッドビジター.
 */
public class BytecodeMethodVisitor
     extends MethodVisitor{
	/** 出力ストリーム. */
	private final PrintStream out_;

	/**
	 * コンストラクタ.
	 * @param out 出力ストリーム
	 */
	public BytecodeMethodVisitor(PrintStream out){
		super(Opcodes.ASM9);
		out_ = out;
	}

	/**
	 * Visits the number of method parameters that can have annotations.
	 * @param parameterCount パラメータ数
	 * @param visible        可視性
	 */
	public void visitAnnotableParameterCount(int parameterCount, boolean visible){
		out_.println("<annotableParameterCount>");
		out_.println("<parameterCount>" + parameterCount + "</parameterCount>");
		out_.println("<visible>" + visible + "</visible>");
		out_.println("</annotableParameterCount>");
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
	 * Visits the default value of this annotation interface method.
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitAnnotationDefault(){
		out_.println("<annotationDefault/>");

		return null;
	}

	/**
	 * Visits a non standard attribute of the field.
	 * @param attribute 属性
	 */
	public void visitAttribute(Attribute attribute){
		out_.println("<attribute>" + attribute + "</attribute>");
	}

	/**
	 * Starts the visit of the method's code, if any (i.e. non abstract method).
	 */
	public void visitCode(){}

	/**
	 * Visits a field instruction.
	 * @param opcode     オペコード
	 * @param owner      所有クラス
	 * @param name       フィールド名
	 * @param descriptor 記述子
	 */
	public void visitFieldInsn(int opcode, String owner, String name, String descriptor){
		out_.println("<fieldInsn>");
		out_.println("<opcode>" + opcode + "</opcode>");
		out_.println("<owner>" + owner + "</owner>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("</fieldInsn>");
	}

	/**
	 * Visits the current state of the local variables and operand stack elements.
	 * @param type     タイプ
	 * @param numLocal 局所変数の数
	 * @param local    局所変数の型
	 * @param numStack スタックの数
	 * @param stack    スタックの型
	 */
	public void visitFrame(int type, int numLocal, Object[] local, int numStack, Object[] stack){
		out_.println("<frame>");
		out_.println("<type_>" + type + "</type_>");
		out_.println("<numLocal>" + numLocal + "</numLocal>");
		if (local != null){
			Arrays.stream(local)
			      .forEach(i-> out_.println("<local>" + i + "</local>"));
		}
		out_.println("<numStack>" + numStack + "</numStack>");
		if (stack != null){
			Arrays.stream(stack)
			      .forEach(i-> out_.println("<stack>" + i + "</stack>"));
		}
		out_.println("</frame>");
	}

	/**
	 * Visits an IINC instruction.
	 * @param varIndex  変数インデックス
	 * @param increment インクリメント
	 */
	public void visitIincInsn(int varIndex, int increment){
		out_.println("<iincInsn>");
		out_.println("<varIndex>" + varIndex + "</varIndex>");
		out_.println("<increment>" + increment + "</increment>");
		out_.println("</iincInsn>");
	}

	/**
	 * Visits a zero operand instruction.
	 * @param opcode オペコード

	 */
	public void visitInsn(int opcode){
		out_.println("<insn>" + opcode + "</insn>");
	}

	/**
	 * Visits an annotation on an instruction.
	 * @param typeRef    型参照
	 * @param typePath   型パス
	 * @param descriptor 記述子
	 * @param visible    可視性
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible){
		out_.println("<insnAnnotation>");
		out_.println("<typeRef>" + typeRef + "</typeRef>");
		out_.println("<typePath>" + typePath + "</typePath>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<visible>" + visible + "</visible>");
		out_.println("</insnAnnotation>");

		return null;
	}

	/**
	 * Visits an instruction with a single int operand.
	 * @param opcode オペコード
	 * @param oprand オペランド
	 */
	public void visitIntInsn(int opcode, int operand){
		out_.println("<intInsn>");
		out_.println("<opcode>" + opcode + "</opcode>");
		out_.println("<operand>" + operand + "</operand>");
		out_.println("</intInsn>");
	}

	/**
	 * Visits an invokedynamic instruction.
	 * @param name                     メソッド名
	 * @param descriptor               記述子
	 * @param bootstrapMethodHandle    ブートストラップメソッド
	 * @param bootstrapMethodArguments ブートストラップメソッド引数
	 */
	public void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object... bootstrapMethodArguments){
		out_.println("<invokeDynamicInsn>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<bootstrapMethodHandle>" + bootstrapMethodHandle + "</bootstrapMethodHandle>");
		if (bootstrapMethodArguments != null){
			Arrays.stream(bootstrapMethodArguments)
			      .forEach(i-> out_.println("<bootstrapMethodArgument>" + escapeXml(i.toString()) + "</bootstrapMethodArgument>"));
		}
		out_.println("</invokeDynamicInsn>");
	}

	/**
	 * Visits a jump instruction.
	 * @param opcode オペコード
	 * @param label  ラベル
	 */
	public void visitJumpInsn(int opcode, Label label){
		out_.println("<jumpInsn>");
		out_.println("<opcode>" + opcode + "</opcode>");
		out_.println("<label>" + label + "</label>");
		out_.println("</jumpInsn>");
	}

	/**
	 * Visits a label.
	 * @param label ラベル
	 */
	public void visitLabel(Label label){
		out_.println("<label>" + label + "</label>");
	}

	/**
	 * Visits a LDC instruction.
	 */
	public void visitLdcInsn(Object value){
		out_.println("<ldcInsn>" + value + "</ldcInsn>");
	}

	/**
	 * Visits a line number declaration.
	 * @param line  行番号
	 * @param start 開始ラベル
	 */
	public void visitLineNumber(int line, Label start){
		out_.println("<lineNumber>");
		out_.println("<line>" + line + "</line>");
		out_.println("<start>" + start + "</start>");
		out_.println("</lineNumber>");
	}

	/**
	 * Visits a local variable declaration.
	 * @param name       局所変数名
	 * @param descriptor 記述子
	 * @param signature  シグネチャ or null
	 * @param start      開始ラベル(inclusive)
	 * @param end        終了ラベル(exclusive)
	 */
	public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index){
		out_.println("<localVariable>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		if (signature != null){
			out_.println("<signature>" + signature + "</signature>");
		}
		out_.println("<start>" + start + "</start>");
		out_.println("<end>" + end + "</end>");
		out_.println("<index>" + index + "</index>");
		out_.println("</localVariable>");
	}

	/**
	 * Visits an annotation on a local variable type.
	 * @param typeRef    型参照
	 * @param typePath   型パス or null
	 * @param start      開始ラベル(inclusive)
	 * @param end        終了ラベル(exclusive)
	 * @param index      インデックス
	 * @param descriptor 記述子
	 * @param visible    可視性
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label[] start, Label[] end, int[] index, String descriptor, boolean visible){
		out_.println("<localVariableAnnotation>");
		out_.println("<typeRef>" + typeRef + "</typeRef>");
		if (typePath != null){
			out_.println("<typePath>" + typePath + "</typePath>");
		}
		if (start != null){
			Arrays.stream(start)
			      .forEach(i-> out_.println("<start>" + i + "</start>"));
		}
		if (end != null){
			Arrays.stream(end)
			      .forEach(i-> out_.println("<end>" + i + "</end>"));
		}
		if (index != null){
			Arrays.stream(index)
			      .forEach(i-> out_.println("<index>" + i + "</index>"));
		}
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<visible>" + visible + "</visible>");
		out_.println("</localVariableAnnotation>");

		return new BytecodeAnnotationVisitor(out_);
	}

	/**
	 * Visits a LOOKUPSWITCH instruction.
	 * @param dflt   デフォルトラベル
	 * @param keys   キー
	 * @param labels ラベル
	 */
	public void visitLookupSwitchInsn(Label dflt, int[] keys, Label[] labels){
		out_.println("<lookupSwitchInsn>");
		out_.println("<dflt>" + dflt + "</dflt>");
		if (keys != null){
			Arrays.stream(keys)
			      .forEach(i-> out_.println("<key>" + i + "</key>"));
		}
		if (labels != null){
			Arrays.stream(labels)
			      .forEach(i-> out_.println("<label>" + i + "</label>"));
		}
		out_.println("</lookupSwitchInsn>");
	}

	/**
	 * Visits the maximum stack size and the maximum number of local variables of the method.
	 * @param maxStack  スタックの最大サイズ
	 * @param maxLocals 局所変数の最大数
	 */
	public void visitMaxs(int maxStack, int maxLocals){
		out_.println("<maxs>");
		out_.println("<maxStack>" + maxStack + "</maxStack>");
		out_.println("<maxLocals>" + maxLocals + "</maxLocals>");
		out_.println("</maxs>");
	}

	/**
	 * Visits a method instruction.
	 * @param opcode      オペコード
	 * @param owner       所有クラス
	 * @param name        メソッド名
	 * @param descriptor  記述子
	 * @param isInterface インタフェースかどうか
	 */
	public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface){
		out_.println("<methodInsn>");
		out_.println("<opcode>" + opcode + "</opcode>");
		out_.println("<owner>" + owner + "</owner>");
		out_.println("<name>" + escapeXml(name) + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<isIface>" + isInterface + "</isIface>");
		out_.println("</methodInsn>");
	}

	/**
	 * Visits a MULTIANEWARRAY instruction.
	 * @param descriptor    記述子
	 * @param numDimensions 次元数
	 */
	public void visitMultiANewArrayInsn(String descriptor, int numDimensions){
		out_.println("<multiANewArrayInsn>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<numDimensions>" + numDimensions + "</numDimensions>");
		out_.println("</multiANewArrayInsn>");
	}

	/**
	 * Visits a parameter of this method.
	 * @param name   パラメータ名
	 * @param access アクセス
	 */
	public void visitParameter(String name, int access){
		out_.println("<parameter>");
		out_.println("<name>" + name + "</name>");
		out_.println("<access>" + access + "</access>");
		out_.println("</parameter>");
	}

	/**
	 * Visits an annotation of a parameter this method.
	 * @param parameter  パラメータ
	 * @param descriptor 記述子
	 * @param visible    可視性
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitParameterAnnotation(int parameter, String descriptor, boolean visible){
		out_.println("<parameterAnnotation>");
		out_.println("<parameter>" + parameter + "</parameter>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<visible>" + visible + "</visible>");
		out_.println("</parameterAnnotation>");

		return null;
	}

	/**
	 * Visits a TABLESWITCH instruction.
	 * @param min    キーの最小値
	 * @param max    キーの最大値
	 * @param dflt   デフォルトラベル
	 * @param labels ラベル(labels[i] = min + i)
	 */
	public void visitTableSwitchInsn(int min, int max, Label dflt, Label... labels){
		out_.println("<tableSwitchInsn>");
		out_.println("<min>" + min + "</min>");
		out_.println("<max>" + max + "</max>");
		out_.println("<dflt>" + dflt + "</dflt>");
		if (labels != null){
			Arrays.stream(labels)
			      .forEach(i-> out_.println("<label>" + i + "</label>"));
		}
		out_.println("</tableSwitchInsn>");
	}

	/**
	 * Visits an annotation on an exception handler type.
	 * @param typeRef    型参照
	 * @param typePath   型パス or null
	 * @param descriptor 記述子
	 * @param visible    可視性
	 * @return アノテーションビジター
	 */
	public AnnotationVisitor visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible){
		out_.println("<tryCatchAnnotation>");
		out_.println("<typeRef>" + typeRef + "</typeRef>");
		if (typePath != null){
			out_.println("<typePath>" + typePath + "</typePath>");
		}
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		out_.println("<visible>" + visible + "</visible>");
		out_.println("</tryCatchAnnotation>");

		return new BytecodeAnnotationVisitor(out_);
	}

	/**
	 * Visits a try catch block.
	 * @param start   開始ラベル
	 * @param end     終了ラベル
	 * @param handler 例外ハンドラ
	 * @param type    例外の型
	 */
	public void visitTryCatchBlock(Label start, Label end, Label handler, String type){
		out_.println("<tryCatchBlock>");
		out_.println("<start>" + start + "</start>");
		out_.println("<end>" + end + "</end>");
		out_.println("<handler>" + handler + "</handler>");
		out_.println("<type_>" + type + "</type_>");
		out_.println("</tryCatchBlock>");
	}

	/**
	 * Visits an annotation on a type in the method signature.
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
	 * Visits a type instruction.
	 * @param opcode オペコード
	 * @param type   型
	 */
	public void visitTypeInsn(int opcode, String type){
		out_.println("<typeInsn>");
		out_.println("<opcode>" + opcode + "</opcode>");
		out_.println("<type_>" + type + "</type_>");
		out_.println("</typeInsn>");
	}

	/**
	 * Visits a local variable instruction.
	 * @param opcode   オペコード
	 * @param varIndex インデックス
	 */
	public void visitVarInsn(int opcode, int varIndex){
		out_.println("<varInsn>");
		out_.println("<opcode>" + opcode + "</opcode>");
		out_.println("<varIndex>" + varIndex + "</varIndex>");
		out_.println("</varInsn>");
	}

	/**
	 * Visits the end of the field.
	 */
	public void visitEnd(){
		out_.println("</method>");
	}

	/** 生成AI製 */
	private String escapeXml(String s) {
	    if (s == null) return "";
	    StringBuilder sb = new StringBuilder();
	    for (char c : s.toCharArray()) {
	        if (c == '&')       sb.append("&amp;");
	        else if (c == '<')  sb.append("&lt;");
	        else if (c == '>')  sb.append("&gt;");
	        else if (c == '"')  sb.append("&quot;");
	        else if (c < 0x20 && c != 0x09 && c != 0x0A && c != 0x0D) {
	            // XML1.0で無効な制御文字 → 16進表記に置換
	            sb.append(String.format("[0x%02X]", (int) c));
	        }
	        else sb.append(c);
	    }
	    return sb.toString();
	}
}