package ab.yu.yu.nz;

import ab.yu.yu.yu.g;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class c {
    public static String a(String str) throws IOException {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Process exec = Runtime.getRuntime().exec(str);
        BufferedReader bufferedReader3 = null;
        try {
            try {
                if (exec.waitFor() != 0) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = new StringBuilder();
                    sb.append("exit value = ");
                    sb.append(exec.exitValue());
                    printStream.println(sb.toString());
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getErrorStream()));
                bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader3;
                g.a(bufferedReader);
                throw th;
            }
        } catch (InterruptedException e) {
            e = e;
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader3;
            g.a(bufferedReader);
            throw th;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String readLine = bufferedReader2.readLine();
                if (readLine == null) {
                    break;
                }
                sb2.append(readLine);
                sb2.append("\n");
            }
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("command : ");
                    sb3.append(str);
                    sb3.append("==========================================feedback : ");
                    sb3.append(sb2.toString());
                    ab.yu.yu.ab.a.c("ShellUtil", sb3.toString());
                    String sb4 = sb2.toString();
                    g.a(bufferedReader);
                    return sb4;
                }
                sb2.append(readLine2);
                sb2.append("\n");
            }
        } catch (InterruptedException e3) {
            e = e3;
            bufferedReader3 = bufferedReader;
            ab.yu.yu.ab.a.d("ShellUtil", e.toString());
            g.a(bufferedReader3);
            return "";
        } catch (Exception e4) {
            e = e4;
            bufferedReader3 = bufferedReader;
            ab.yu.yu.ab.a.d("ShellUtil", e.toString());
            g.a(bufferedReader3);
            return "";
        } catch (Throwable th3) {
            th = th3;
            g.a(bufferedReader);
            throw th;
        }
    }
}
