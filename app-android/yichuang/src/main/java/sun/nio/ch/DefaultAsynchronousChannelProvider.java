package sun.nio.ch;

import java.nio.channels.spi.AsynchronousChannelProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class DefaultAsynchronousChannelProvider {
    private DefaultAsynchronousChannelProvider() {
    }

    private static AsynchronousChannelProvider createProvider(String cn) {
        try {
            try {
                return (AsynchronousChannelProvider) Class.forName(cn).newInstance();
            } catch (IllegalAccessException | InstantiationException x) {
                throw new AssertionError(x);
            }
        } catch (ClassNotFoundException x2) {
            throw new AssertionError(x2);
        }
    }

    public static AsynchronousChannelProvider create() {
        return createProvider("sun.nio.ch.LinuxAsynchronousChannelProvider");
    }
}
