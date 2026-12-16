package java.security;

import java.security.Provider;
import java.util.Objects;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jdk.internal.util.random.RandomSupport;
import sun.security.jca.GetInstance;
import sun.security.jca.Providers;

@RandomSupport.RandomGeneratorProperties(isStochastic = true, name = "SecureRandom")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SecureRandom extends Random {
    private static volatile SecureRandom seedGenerator = null;
    static final long serialVersionUID = 4940670005562187L;
    private String algorithm;
    private long counter;
    private MessageDigest digest;
    private Provider provider;
    private byte[] randomBytes;
    private int randomBytesUsed;
    private SecureRandomSpi secureRandomSpi;
    private byte[] state;
    private final boolean threadSafe;

    public SecureRandom() {
        super(0L);
        this.provider = null;
        this.secureRandomSpi = null;
        this.digest = null;
        getDefaultPRNG(false, null);
        this.threadSafe = getThreadSafe();
    }

    private boolean getThreadSafe() {
        if (this.provider == null || this.algorithm == null) {
            return false;
        }
        return Boolean.parseBoolean(this.provider.getProperty("SecureRandom." + this.algorithm + " ThreadSafe", "false"));
    }

    public SecureRandom(byte[] seed) {
        super(0L);
        this.provider = null;
        this.secureRandomSpi = null;
        this.digest = null;
        getDefaultPRNG(true, seed);
        this.threadSafe = getThreadSafe();
    }

    private void getDefaultPRNG(boolean setSeed, byte[] seed) {
        String prng = getPrngAlgorithm();
        if (prng == null) {
            throw new IllegalStateException("No SecureRandom implementation!");
        }
        try {
            SecureRandom random = getInstance(prng);
            this.secureRandomSpi = random.secureRandomSpi;
            this.provider = random.getProvider();
            if (setSeed) {
                this.secureRandomSpi.engineSetSeed(seed);
            }
            if (getClass() == SecureRandom.class) {
                this.algorithm = prng;
            }
        } catch (NoSuchAlgorithmException nsae) {
            throw new RuntimeException(nsae);
        }
    }

    private static String getPrngAlgorithm() {
        for (Provider p : Providers.getProviderList().providers()) {
            for (Provider.Service s : p.getServices()) {
                if (s.getType().equals("SecureRandom")) {
                    return s.getAlgorithm();
                }
            }
        }
        return null;
    }

    protected SecureRandom(SecureRandomSpi secureRandomSpi, Provider provider) {
        this(secureRandomSpi, provider, null);
    }

    private SecureRandom(SecureRandomSpi secureRandomSpi, Provider provider, String algorithm) {
        super(0L);
        this.provider = null;
        this.secureRandomSpi = null;
        this.digest = null;
        this.secureRandomSpi = secureRandomSpi;
        this.provider = provider;
        this.algorithm = algorithm;
        this.threadSafe = getThreadSafe();
    }

    private String getProviderName() {
        return this.provider == null ? "(no provider)" : this.provider.getName();
    }

    public static SecureRandom getInstance(String algorithm) throws NoSuchAlgorithmException {
        Objects.requireNonNull(algorithm, "null algorithm name");
        GetInstance.Instance instance = GetInstance.getInstance("SecureRandom", (Class<?>) SecureRandomSpi.class, algorithm);
        return new SecureRandom((SecureRandomSpi) instance.impl, instance.provider, algorithm);
    }

    public static SecureRandom getInstance(String algorithm, String provider) throws NoSuchAlgorithmException, NoSuchProviderException {
        Objects.requireNonNull(algorithm, "null algorithm name");
        GetInstance.Instance instance = GetInstance.getInstance("SecureRandom", (Class<?>) SecureRandomSpi.class, algorithm, provider);
        return new SecureRandom((SecureRandomSpi) instance.impl, instance.provider, algorithm);
    }

    public static SecureRandom getInstance(String algorithm, Provider provider) throws NoSuchAlgorithmException {
        Objects.requireNonNull(algorithm, "null algorithm name");
        GetInstance.Instance instance = GetInstance.getInstance("SecureRandom", (Class<?>) SecureRandomSpi.class, algorithm, provider);
        return new SecureRandom((SecureRandomSpi) instance.impl, instance.provider, algorithm);
    }

    public static SecureRandom getInstance(String algorithm, SecureRandomParameters params) throws NoSuchAlgorithmException {
        Objects.requireNonNull(algorithm, "null algorithm name");
        if (params == null) {
            throw new IllegalArgumentException("params cannot be null");
        }
        GetInstance.Instance instance = GetInstance.getInstance("SecureRandom", (Class<?>) SecureRandomSpi.class, algorithm, params);
        return new SecureRandom((SecureRandomSpi) instance.impl, instance.provider, algorithm);
    }

    public static SecureRandom getInstance(String algorithm, SecureRandomParameters params, String provider) throws NoSuchAlgorithmException, NoSuchProviderException {
        Objects.requireNonNull(algorithm, "null algorithm name");
        if (params == null) {
            throw new IllegalArgumentException("params cannot be null");
        }
        GetInstance.Instance instance = GetInstance.getInstance("SecureRandom", (Class<?>) SecureRandomSpi.class, algorithm, params, provider);
        return new SecureRandom((SecureRandomSpi) instance.impl, instance.provider, algorithm);
    }

    public static SecureRandom getInstance(String algorithm, SecureRandomParameters params, Provider provider) throws NoSuchAlgorithmException {
        Objects.requireNonNull(algorithm, "null algorithm name");
        if (params == null) {
            throw new IllegalArgumentException("params cannot be null");
        }
        GetInstance.Instance instance = GetInstance.getInstance("SecureRandom", (Class<?>) SecureRandomSpi.class, algorithm, params, provider);
        return new SecureRandom((SecureRandomSpi) instance.impl, instance.provider, algorithm);
    }

    public final Provider getProvider() {
        return this.provider;
    }

    public String getAlgorithm() {
        return Objects.toString(this.algorithm, "unknown");
    }

    public String toString() {
        return this.secureRandomSpi.toString();
    }

    public SecureRandomParameters getParameters() {
        return this.secureRandomSpi.engineGetParameters();
    }

    public void setSeed(byte[] seed) {
        if (this.threadSafe) {
            this.secureRandomSpi.engineSetSeed(seed);
        } else {
            synchronized (this) {
                this.secureRandomSpi.engineSetSeed(seed);
            }
        }
    }

    @Override // java.util.Random
    public void setSeed(long seed) {
        if (seed != 0) {
            setSeed(longToByteArray(seed));
        }
    }

    @Override // java.util.Random, java.util.random.RandomGenerator
    public void nextBytes(byte[] bytes) {
        if (this.threadSafe) {
            this.secureRandomSpi.engineNextBytes(bytes);
        } else {
            synchronized (this) {
                this.secureRandomSpi.engineNextBytes(bytes);
            }
        }
    }

    public void nextBytes(byte[] bytes, SecureRandomParameters params) {
        if (params == null) {
            throw new IllegalArgumentException("params cannot be null");
        }
        if (this.threadSafe) {
            this.secureRandomSpi.engineNextBytes((byte[]) Objects.requireNonNull(bytes), params);
        } else {
            synchronized (this) {
                this.secureRandomSpi.engineNextBytes((byte[]) Objects.requireNonNull(bytes), params);
            }
        }
    }

    @Override // java.util.Random
    protected final int next(int numBits) {
        int numBytes = (numBits + 7) / 8;
        byte[] b = new byte[numBytes];
        int next = 0;
        nextBytes(b);
        for (int i = 0; i < numBytes; i++) {
            next = (next << 8) + (b[i] & Character.DIRECTIONALITY_UNDEFINED);
        }
        int i2 = numBytes * 8;
        return next >>> (i2 - numBits);
    }

    public static byte[] getSeed(int numBytes) {
        SecureRandom seedGen = seedGenerator;
        if (seedGen == null) {
            seedGen = new SecureRandom();
            seedGenerator = seedGen;
        }
        return seedGen.generateSeed(numBytes);
    }

    public byte[] generateSeed(int numBytes) {
        byte[] engineGenerateSeed;
        if (numBytes < 0) {
            throw new IllegalArgumentException("numBytes cannot be negative");
        }
        if (this.threadSafe) {
            return this.secureRandomSpi.engineGenerateSeed(numBytes);
        }
        synchronized (this) {
            engineGenerateSeed = this.secureRandomSpi.engineGenerateSeed(numBytes);
        }
        return engineGenerateSeed;
    }

    private static byte[] longToByteArray(long l) {
        byte[] retVal = new byte[8];
        for (int i = 0; i < 8; i++) {
            retVal[i] = (byte) l;
            l >>= 8;
        }
        return retVal;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class StrongPatternHolder {
        private static Pattern pattern = Pattern.compile("\\s*([\\S&&[^:,]]*)(\\:([\\S&&[^,]]*))?\\s*(\\,(.*))?");

        private StrongPatternHolder() {
        }
    }

    public static SecureRandom getInstanceStrong() throws NoSuchAlgorithmException {
        String property = (String) AccessController.doPrivileged(new PrivilegedAction<String>() { // from class: java.security.SecureRandom.1
            @Override // java.security.PrivilegedAction
            public String run() {
                return Security.getProperty("securerandom.strongAlgorithms");
            }
        });
        if (property == null || property.isEmpty()) {
            throw new NoSuchAlgorithmException("Null/empty securerandom.strongAlgorithms Security Property");
        }
        String remainder = property;
        while (remainder != null) {
            Matcher m = StrongPatternHolder.pattern.matcher(remainder);
            if (m.matches()) {
                String alg = m.group(1);
                String prov = m.group(3);
                try {
                    if (prov == null) {
                        return getInstance(alg);
                    }
                    return getInstance(alg, prov);
                } catch (NoSuchAlgorithmException | NoSuchProviderException e) {
                    remainder = m.group(5);
                }
            } else {
                remainder = null;
            }
        }
        throw new NoSuchAlgorithmException("No strong SecureRandom impls available: " + property);
    }

    public void reseed() {
        if (this.threadSafe) {
            this.secureRandomSpi.engineReseed(null);
        } else {
            synchronized (this) {
                this.secureRandomSpi.engineReseed(null);
            }
        }
    }

    public void reseed(SecureRandomParameters params) {
        if (params == null) {
            throw new IllegalArgumentException("params cannot be null");
        }
        if (this.threadSafe) {
            this.secureRandomSpi.engineReseed(params);
        } else {
            synchronized (this) {
                this.secureRandomSpi.engineReseed(params);
            }
        }
    }
}
