package gov.nist.core;

import java.text.ParseException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class ParserCore {
    public static final boolean debug = Debug.parserDebug;
    static int nesting_level;
    protected LexerCore lexer;

    /* JADX INFO: Access modifiers changed from: protected */
    public void dbg_enter(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < nesting_level; i2++) {
            stringBuffer.append(Separators.GREATER_THAN);
        }
        if (debug) {
            System.out.println(((Object) stringBuffer) + str + "\nlexer buffer = \n" + this.lexer.getRest());
        }
        nesting_level++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dbg_leave(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < nesting_level; i2++) {
            stringBuffer.append(Separators.LESS_THAN);
        }
        if (debug) {
            System.out.println(((Object) stringBuffer) + str + "\nlexer buffer = \n" + this.lexer.getRest());
        }
        nesting_level--;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NameValue nameValue() throws ParseException {
        return nameValue('=');
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NameValue nameValue(char c2) throws ParseException {
        String str;
        if (debug) {
            dbg_enter("nameValue");
        }
        try {
            this.lexer.match(4095);
            Token nextToken = this.lexer.getNextToken();
            this.lexer.SPorHT();
            boolean z = false;
            try {
                if (this.lexer.lookAhead(0) != c2) {
                    NameValue nameValue = new NameValue(nextToken.tokenValue, "", true);
                    if (debug) {
                        dbg_leave("nameValue");
                    }
                    return nameValue;
                }
                this.lexer.consume(1);
                this.lexer.SPorHT();
                boolean z2 = false;
                if (this.lexer.lookAhead(0) == '\"') {
                    str = this.lexer.quotedString();
                    z = true;
                } else {
                    this.lexer.match(4095);
                    String str2 = this.lexer.getNextToken().tokenValue;
                    if (str2 == null) {
                        z2 = true;
                        str = "";
                    } else {
                        str = str2;
                    }
                }
                NameValue nameValue2 = new NameValue(nextToken.tokenValue, str, z2);
                if (z) {
                    nameValue2.setQuotedValue();
                }
                if (debug) {
                    dbg_leave("nameValue");
                }
                return nameValue2;
            } catch (ParseException e2) {
                NameValue nameValue3 = new NameValue(nextToken.tokenValue, null, false);
                if (debug) {
                    dbg_leave("nameValue");
                }
                return nameValue3;
            }
        } catch (Throwable th) {
            if (debug) {
                dbg_leave("nameValue");
            }
            throw th;
        }
    }

    protected void peekLine(String str) {
        if (debug) {
            Debug.println(str + " " + this.lexer.peekLine());
        }
    }
}
