package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class PerMessageDeflateClientExtensionHandshaker implements WebSocketClientExtensionHandshaker {
    private final boolean allowClientNoContext;
    private final boolean allowClientWindowSize;
    private final int compressionLevel;
    private final boolean requestedServerNoContext;
    private final int requestedServerWindowSize;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class PermessageDeflateExtension implements WebSocketClientExtension {
        private final boolean clientNoContext;
        private final int clientWindowSize;
        private final boolean serverNoContext;
        private final int serverWindowSize;

        public PermessageDeflateExtension(boolean z, int i2, boolean z2, int i3) {
            this.serverNoContext = z;
            this.serverWindowSize = i2;
            this.clientNoContext = z2;
            this.clientWindowSize = i3;
        }

        @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
        public WebSocketExtensionDecoder newExtensionDecoder() {
            return new PerMessageDeflateDecoder(this.serverNoContext);
        }

        @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
        public WebSocketExtensionEncoder newExtensionEncoder() {
            return new PerMessageDeflateEncoder(PerMessageDeflateClientExtensionHandshaker.this.compressionLevel, this.clientWindowSize, this.clientNoContext);
        }

        @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
        public int rsv() {
            return 4;
        }
    }

    public PerMessageDeflateClientExtensionHandshaker() {
        this(6, ZlibCodecFactory.isSupportingWindowSizeAndMemLevel(), 15, false, false);
    }

    public PerMessageDeflateClientExtensionHandshaker(int i2, boolean z, int i3, boolean z2, boolean z3) {
        if (i3 > 15 || i3 < 8) {
            throw new IllegalArgumentException("requestedServerWindowSize: " + i3 + " (expected: 8-15)");
        }
        if (i2 < 0 || i2 > 9) {
            throw new IllegalArgumentException("compressionLevel: " + i2 + " (expected: 0-9)");
        }
        this.compressionLevel = i2;
        this.allowClientWindowSize = z;
        this.requestedServerWindowSize = i3;
        this.allowClientNoContext = z2;
        this.requestedServerNoContext = z3;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker
    public WebSocketClientExtension handshakeExtension(WebSocketExtensionData webSocketExtensionData) {
        if (!PerMessageDeflateServerExtensionHandshaker.PERMESSAGE_DEFLATE_EXTENSION.equals(webSocketExtensionData.name())) {
            return null;
        }
        Iterator<Map.Entry<String, String>> iterator2 = webSocketExtensionData.parameters().entrySet().iterator2();
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        int i2 = 15;
        boolean z4 = false;
        int i3 = 15;
        while (z2 && iterator2.getHasNext()) {
            Map.Entry<String, String> next = iterator2.next();
            if (PerMessageDeflateServerExtensionHandshaker.CLIENT_MAX_WINDOW.equalsIgnoreCase(next.getKey())) {
                if (this.allowClientWindowSize) {
                    i3 = Integer.parseInt(next.getValue());
                } else {
                    z2 = false;
                }
            } else if (PerMessageDeflateServerExtensionHandshaker.SERVER_MAX_WINDOW.equalsIgnoreCase(next.getKey())) {
                i2 = Integer.parseInt(next.getValue());
                if (i3 <= 15 && i3 >= 8) {
                }
                z2 = false;
            } else if (!PerMessageDeflateServerExtensionHandshaker.CLIENT_NO_CONTEXT.equalsIgnoreCase(next.getKey())) {
                if (PerMessageDeflateServerExtensionHandshaker.SERVER_NO_CONTEXT.equalsIgnoreCase(next.getKey()) && this.requestedServerNoContext) {
                    z3 = true;
                }
                z2 = false;
            } else if (this.allowClientNoContext) {
                z4 = true;
            } else {
                z2 = false;
            }
        }
        if ((!this.requestedServerNoContext || z3) && this.requestedServerWindowSize == i2) {
            z = z2;
        }
        if (z) {
            return new PermessageDeflateExtension(z3, i2, z4, i3);
        }
        return null;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker
    public WebSocketExtensionData newRequestData() {
        HashMap hashMap = new HashMap(4);
        if (this.requestedServerWindowSize != 15) {
            hashMap.put(PerMessageDeflateServerExtensionHandshaker.SERVER_NO_CONTEXT, null);
        }
        if (this.allowClientNoContext) {
            hashMap.put(PerMessageDeflateServerExtensionHandshaker.CLIENT_NO_CONTEXT, null);
        }
        int i2 = this.requestedServerWindowSize;
        if (i2 != 15) {
            hashMap.put(PerMessageDeflateServerExtensionHandshaker.SERVER_MAX_WINDOW, Integer.toString(i2));
        }
        if (this.allowClientWindowSize) {
            hashMap.put(PerMessageDeflateServerExtensionHandshaker.CLIENT_MAX_WINDOW, null);
        }
        return new WebSocketExtensionData(PerMessageDeflateServerExtensionHandshaker.PERMESSAGE_DEFLATE_EXTENSION, hashMap);
    }
}
