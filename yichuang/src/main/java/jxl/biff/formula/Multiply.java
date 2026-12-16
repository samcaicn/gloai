package jxl.biff.formula;

import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Multiply extends BinaryOperator implements ParsedThing {
    @Override // jxl.biff.formula.Operator
    public int getPrecedence() {
        return 3;
    }

    @Override // jxl.biff.formula.BinaryOperator
    public String getSymbol() {
        return WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD;
    }

    @Override // jxl.biff.formula.BinaryOperator
    public Token getToken() {
        return Token.MULTIPLY;
    }
}
