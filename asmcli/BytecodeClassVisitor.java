import java.io.PrintStream;
import java.util.Arrays;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.ModuleVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.RecordComponentVisitor;
import org.objectweb.asm.TypePath;

/**
 * クラスビジター.
 */
public class BytecodeClassVisitor
     extends ClassVisitor{
	/** 名前空間. */
	private final String ns_;

	/** 出力ストリーム. */
	private final PrintStream out_;

	/**
	 * コンストラクタ.
	 * @param ns  名前空間
	 * @param out 出力ストリーム
	 */
	public BytecodeClassVisitor(String ns, PrintStream out){
		super(Opcodes.ASM9);
		ns_  = ns;
		out_ = out;
	}

	/**
	 * Visits the header of the class.
	 * @param version    バージョン
	 * @param access     アクセス
	 * @param name       クラス名
	 * @param signature  シグネチャ or null
	 * @param superName  スーパークラス名
	 * @param interfaces インタフェース or null
	 */
	public void visit(int version, int access, String name, String signature, String superName, String[] interfaces){
		out_.println("<bytecode:Bytecode xmlns:bytecode=\"" + ns_ + "\">");
		out_.println("<classProperty>");
		out_.println("<version>" + version + "</version>");
		out_.println("<access>" + access + "</access>");
		out_.println("<name>" + name + "</name>");
		if (signature != null){
			out_.println("<signature>" + signature + "</signature>");
		}
		out_.println("<superName>" + superName + "</superName>");
		if (interfaces != null){
			Arrays.stream(interfaces)
			      .forEach(i-> out_.println("<interface>" + i + "</interface>"));
		}
		out_.println("</classProperty>");
	}

	/**
	 * Visits an annotation of the class.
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
	 * Visits a non standard attribute of the class.
	 * @param attribute 属性
	 */
	public void visitAttribute(Attribute attribute){
		out_.println("<attribute>" + attribute + "</attribute>");
	}

	/**
	 * Visits a field of the class.
	 * @param access     アクセス
	 * @param name       フィールド名
	 * @param descriptor 記述子
	 * @param signature  シグネチャ or null
	 * @param value      値 or null
	 * @return フィールドビジター
	 */
	public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value){
		out_.println("<field>");
		out_.println("<fieldProperty>");
		out_.println("<access>" + access + "</access>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		if (signature != null){
			out_.println("<signature>" + signature + "</signature>");
		}
		if (value != null){
			out_.println("<value>" + value + "</value>");
		}
		out_.println("</fieldProperty>");

		return new BytecodeFieldVisitor(out_);
	}

	/**
	 * Visits information about an inner class.
	 * @param name      内部クラス名
	 * @param outerName 外部クラス名 or null
	 * @param innerName 単純名 or null
	 * @param access    アクセス
	 */
	public void visitInnerClass(String name, String outerName, String innerName, int access){
		out_.println("<innerClass>");
		out_.println("<name>" + name + "</name>");
		if (outerName != null){
			out_.println("<outerName>" + outerName + "</outerName>");
		}
		if (innerName != null){
			out_.println("<innerName>" + innerName + "</innerName>");
		}
		out_.println("<access>" + access + "</access>");
		out_.println("</innerClass>");
	}

	/**
	 * Visits a method of the class.
	 * @param access     アクセス
	 * @param name       メソッド名
	 * @param descriptor 記述子
	 * @param signature  シグネチャ or null
	 * @param exceptions 例外 or null
	 * @return メソッドビジター
	 */
	public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions){
		out_.println("<method>");
		out_.println("<methodProperty>");
		out_.println("<access>" + access + "</access>");
		out_.println("<name>" + escapeXml(name) + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		if (signature != null){
			out_.println("<signature>" + signature + "</signature>");
		}
		if (exceptions != null){
			Arrays.stream(exceptions)
			      .forEach(i-> out_.println("<exception>" + i + "</exception>"));
		}
		out_.println("</methodProperty>");

		return new BytecodeMethodVisitor(out_);
	}

	/**
	 * Visit the module corresponding to the class.
	 * @param name    モジュール名
	 * @param access  アクセス
	 * @param version バージョン or null
	 * @return モジュールビジター
	 */
	public ModuleVisitor visitModule(String name, int access, String version){
		out_.println("<module>");
		out_.println("<moduleProperty>");
		out_.println("<name>" + name + "</name>");
		out_.println("<access>" + access + "</access>");
		if (version != null){
			out_.println("<version>" + version + "</version>");
		}
		out_.println("</moduleProperty>");

		return new BytecodeModuleVisitor(out_);
	}

	/**
	 * Visits the nest host class of the class.
	 * @param nestHost ネストホスト
	 */
	public void visitNestHost(String nestHost){
		out_.println("<nestHost>" + nestHost + "</nestHost>");
	}

	/**
	 * Visits a member of the nest.
	 * @param nestMember ネストメンバ
	 */
	public void visitNestMember(String nestMember){
		out_.println("<nestMember>" + nestMember + "</nestMember>");
	}

	/**
	 * Visits the enclosing class of the class.
	 * @param owner      所有クラス
	 * @param name       外部クラス名 or null
	 * @param descriptor 記述子 or null
	 */
	public void visitOuterClass(String owner, String name, String descriptor){
		out_.println("<outerClass>");
		out_.println("<owner>" + owner + "</owner>");
		if (name != null){
			out_.println("<name>" + name + "</name>");
		}
		if (descriptor != null){
			out_.println("<descriptor>" + descriptor + "</descriptor>");
		}
		out_.println("</outerClass>");
	}

	/**
	 * Visits a permitted subclasses.
	 * @param permittedSubclass サブクラス
	 */
	public void visitPermittedSubclass(String permittedSubclass){
		out_.println("<permittedSubclass>" + permittedSubclass + "</permittedSubclass>");
	}

	/**
	 * Visits a record component of the class.
	 * @param name       レコードコンポーネント名
	 * @param descriptor 記述子
	 * @param signature  シグネチャ or null
	 * @return レコードコンポーネントビジター
	 */
	public RecordComponentVisitor visitRecordComponent(String name, String descriptor, String signature){
		out_.println("<recordComponent>");
		out_.println("<name>" + name + "</name>");
		out_.println("<descriptor>" + descriptor + "</descriptor>");
		if (signature != null){
			out_.println("<signature>" + signature + "</signature>");
		}

		return new BytecodeRecordComponentVisitor(out_);
	}

	/**
	 * Visits the source of the class.<br>
	 * 【暫定】両方ともnullだと空要素になるので、ひとまずsourceNameは必須とする.
	 * @param source ソースファイル名 or null
	 * @param debug  デバッグ情報 or null
	 */
	public void visitSource(String source, String debug){
		out_.println("<source>");
/*
		if (source != null){
			out_.println("<sourceName>" + source + "</sourceName>");
		}
*/
		out_.println("<sourceName>" + source + "</sourceName>");
		if (debug != null){
			out_.println("<debug>" + debug + "</debug>");
		}
		out_.println("</source>");
	}

	/**
	 * Visits an annotation on a type in the class signature.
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
	 * Visits the end of the class.
	 */
	public void visitEnd(){
		out_.println("</bytecode:Bytecode>");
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