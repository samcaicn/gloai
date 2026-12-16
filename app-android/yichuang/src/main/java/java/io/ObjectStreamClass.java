package java.io;

import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.RecordComponent;
import java.security.AccessController;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.function.IntFunction;
import sun.misc.Unsafe;
import sun.reflect.CallerSensitive;
import sun.reflect.Reflection;
import sun.reflect.misc.ReflectUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ObjectStreamClass implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int MAX_SDK_TARGET_FOR_CLINIT_UIDGEN_WORKAROUND = 23;
    private static final long serialVersionUID = -6120832682080437368L;
    private MethodHandle canonicalCtr;
    private Class<?> cl;
    private Constructor<?> cons;
    private volatile ClassDataSlot[] dataLayout;
    private ExceptionInfo defaultSerializeEx;
    private MethodHandle deserializationCtr;
    private DeserializationConstructorsCache deserializationCtrs;
    private ExceptionInfo deserializeEx;
    private boolean externalizable;
    private FieldReflector fieldRefl;
    private ObjectStreamField[] fields;
    private boolean hasBlockExternalData = true;
    private boolean hasWriteObjectData;
    private boolean initialized;
    private boolean isEnum;
    private boolean isProxy;
    private boolean isRecord;
    private ObjectStreamClass localDesc;
    private String name;
    private int numObjFields;
    private int primDataSize;
    private Method readObjectMethod;
    private Method readObjectNoDataMethod;
    private Method readResolveMethod;
    private ClassNotFoundException resolveEx;
    private boolean serializable;
    private ExceptionInfo serializeEx;
    private volatile Long suid;
    private ObjectStreamClass superDesc;
    private Method writeObjectMethod;
    private Method writeReplaceMethod;
    public static final ObjectStreamField[] NO_FIELDS = new ObjectStreamField[0];
    private static final ObjectStreamField[] serialPersistentFields = NO_FIELDS;
    public static DefaultSUIDCompatibilityListener suidCompatibilityListener = new DefaultSUIDCompatibilityListener() { // from class: java.io.ObjectStreamClass$$ExternalSyntheticLambda2
        @Override // java.io.ObjectStreamClass.DefaultSUIDCompatibilityListener
        public final void warnDefaultSUIDTargetVersionDependent(Class cls, long j) {
            System.logW("Class " + cls.getCanonicalName() + " relies on its default SUID which is dependent on the app's targetSdkVersion. To avoid problems during upgrade add the following to class " + cls.getCanonicalName() + "\n    private static final long serialVersionUID = " + j + "L;");
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface DefaultSUIDCompatibilityListener {
        void warnDefaultSUIDTargetVersionDependent(Class<?> cls, long j);
    }

    private static native boolean hasStaticInitializer(Class<?> cls, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Caches {
        static final ConcurrentMap<WeakClassKey, Reference<?>> localDescs = new ConcurrentHashMap();
        static final ConcurrentMap<FieldReflectorKey, Reference<?>> reflectors = new ConcurrentHashMap();
        private static final ReferenceQueue<Class<?>> localDescsQueue = new ReferenceQueue<>();
        private static final ReferenceQueue<Class<?>> reflectorsQueue = new ReferenceQueue<>();

        private Caches() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ExceptionInfo {
        private final String className;
        private final String message;

        ExceptionInfo(String cn, String msg) {
            this.className = cn;
            this.message = msg;
        }

        InvalidClassException newInvalidClassException() {
            return new InvalidClassException(this.className, this.message);
        }
    }

    public static ObjectStreamClass lookup(Class<?> cl) {
        return lookup(cl, $assertionsDisabled);
    }

    public static ObjectStreamClass lookupAny(Class<?> cl) {
        return lookup(cl, true);
    }

    public String getName() {
        return this.name;
    }

    public long getSerialVersionUID() {
        if (this.suid == null) {
            if (this.isRecord) {
                return 0L;
            }
            this.suid = (Long) AccessController.doPrivileged(new PrivilegedAction<Long>() { // from class: java.io.ObjectStreamClass.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedAction
                public Long run() {
                    return Long.valueOf(ObjectStreamClass.computeDefaultSUID(ObjectStreamClass.this.cl));
                }
            });
        }
        return this.suid.longValue();
    }

    @CallerSensitive
    public Class<?> forClass() {
        if (this.cl == null) {
            return null;
        }
        requireInitialized();
        if (System.getSecurityManager() != null) {
            Class<?> caller = Reflection.getCallerClass();
            if (ReflectUtil.needsPackageAccessCheck(caller.getClassLoader(), this.cl.getClassLoader())) {
                ReflectUtil.checkPackageAccess(this.cl);
            }
        }
        Class<?> caller2 = this.cl;
        return caller2;
    }

    public ObjectStreamField[] getFields() {
        return getFields(true);
    }

    public ObjectStreamField getField(String name) {
        return getField(name, null);
    }

    public String toString() {
        return this.name + ": static final long serialVersionUID = " + getSerialVersionUID() + "L;";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ObjectStreamClass lookup(Class<?> cl, boolean all) {
        if (!all && !Serializable.class.isAssignableFrom(cl)) {
            return null;
        }
        processQueue(Caches.localDescsQueue, Caches.localDescs);
        WeakClassKey key = new WeakClassKey(cl, Caches.localDescsQueue);
        Reference<?> ref = Caches.localDescs.get(key);
        Object entry = null;
        if (ref != null) {
            entry = ref.get();
        }
        EntryFuture future = null;
        if (entry == null) {
            EntryFuture newEntry = new EntryFuture();
            Reference<?> newRef = new SoftReference<>(newEntry);
            do {
                if (ref != null) {
                    Caches.localDescs.remove(key, ref);
                }
                ref = Caches.localDescs.putIfAbsent(key, newRef);
                if (ref != null) {
                    entry = ref.get();
                }
                if (ref == null) {
                    break;
                }
            } while (entry == null);
            if (entry == null) {
                future = newEntry;
            }
        }
        if (entry instanceof ObjectStreamClass) {
            return (ObjectStreamClass) entry;
        }
        if (entry instanceof EntryFuture) {
            future = (EntryFuture) entry;
            if (future.getOwner() == Thread.currentThread()) {
                entry = null;
            } else {
                entry = future.get();
            }
        }
        if (entry == null) {
            try {
                Object entry2 = new ObjectStreamClass(cl);
                entry = entry2;
            } catch (Throwable th) {
                entry = th;
            }
            if (future.set(entry)) {
                Caches.localDescs.put(key, new SoftReference(entry));
            } else {
                entry = future.get();
            }
        }
        if (entry instanceof ObjectStreamClass) {
            return (ObjectStreamClass) entry;
        }
        if (entry instanceof RuntimeException) {
            throw ((RuntimeException) entry);
        }
        if (entry instanceof Error) {
            throw ((Error) entry);
        }
        throw new InternalError("unexpected entry: " + entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class EntryFuture {
        private static final Object unset = new Object();
        private Object entry;
        private final Thread owner;

        private EntryFuture() {
            this.owner = Thread.currentThread();
            this.entry = unset;
        }

        synchronized boolean set(Object entry) {
            if (this.entry != unset) {
                return ObjectStreamClass.$assertionsDisabled;
            }
            this.entry = entry;
            notifyAll();
            return true;
        }

        synchronized Object get() {
            boolean interrupted = ObjectStreamClass.$assertionsDisabled;
            while (this.entry == unset) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    interrupted = true;
                }
            }
            if (interrupted) {
                AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: java.io.ObjectStreamClass.EntryFuture.1
                    @Override // java.security.PrivilegedAction
                    public Void run() {
                        Thread.currentThread().interrupt();
                        return null;
                    }
                });
            }
            return this.entry;
        }

        Thread getOwner() {
            return this.owner;
        }
    }

    private ObjectStreamClass(final Class<?> cl) {
        this.cl = cl;
        this.name = cl.getName();
        this.isProxy = Proxy.isProxyClass(cl);
        this.isEnum = Enum.class.isAssignableFrom(cl);
        this.isRecord = cl.isRecord();
        this.serializable = Serializable.class.isAssignableFrom(cl);
        this.externalizable = Externalizable.class.isAssignableFrom(cl);
        Class<?> superCl = cl.getSuperclass();
        this.superDesc = superCl != null ? lookup(superCl, $assertionsDisabled) : null;
        this.localDesc = this;
        if (this.serializable) {
            AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: java.io.ObjectStreamClass.2
                @Override // java.security.PrivilegedAction
                public Void run() {
                    if (ObjectStreamClass.this.isEnum) {
                        ObjectStreamClass.this.suid = 0L;
                        ObjectStreamClass.this.fields = ObjectStreamClass.NO_FIELDS;
                        return null;
                    }
                    if (cl.isArray()) {
                        ObjectStreamClass.this.fields = ObjectStreamClass.NO_FIELDS;
                        return null;
                    }
                    ObjectStreamClass.this.suid = ObjectStreamClass.getDeclaredSUID(cl);
                    try {
                        ObjectStreamClass.this.fields = ObjectStreamClass.getSerialFields(cl);
                        ObjectStreamClass.this.computeFieldOffsets();
                    } catch (InvalidClassException e) {
                        ObjectStreamClass objectStreamClass = ObjectStreamClass.this;
                        ObjectStreamClass objectStreamClass2 = ObjectStreamClass.this;
                        ExceptionInfo exceptionInfo = new ExceptionInfo(e.classname, e.getMessage());
                        objectStreamClass2.deserializeEx = exceptionInfo;
                        objectStreamClass.serializeEx = exceptionInfo;
                        ObjectStreamClass.this.fields = ObjectStreamClass.NO_FIELDS;
                    }
                    if (ObjectStreamClass.this.isRecord) {
                        ObjectStreamClass.this.canonicalCtr = ObjectStreamClass.canonicalRecordCtr(cl);
                        ObjectStreamClass.this.deserializationCtrs = new DeserializationConstructorsCache();
                    } else if (ObjectStreamClass.this.externalizable) {
                        ObjectStreamClass.this.cons = ObjectStreamClass.getExternalizableConstructor(cl);
                    } else {
                        ObjectStreamClass.this.cons = ObjectStreamClass.getSerializableConstructor(cl);
                        ObjectStreamClass.this.writeObjectMethod = ObjectStreamClass.getPrivateMethod(cl, "writeObject", new Class[]{ObjectOutputStream.class}, Void.TYPE);
                        ObjectStreamClass.this.readObjectMethod = ObjectStreamClass.getPrivateMethod(cl, "readObject", new Class[]{ObjectInputStream.class}, Void.TYPE);
                        ObjectStreamClass.this.readObjectNoDataMethod = ObjectStreamClass.getPrivateMethod(cl, "readObjectNoData", null, Void.TYPE);
                        ObjectStreamClass.this.hasWriteObjectData = ObjectStreamClass.this.writeObjectMethod != null;
                    }
                    ObjectStreamClass.this.writeReplaceMethod = ObjectStreamClass.getInheritableMethod(cl, "writeReplace", null, Object.class);
                    ObjectStreamClass.this.readResolveMethod = ObjectStreamClass.getInheritableMethod(cl, "readResolve", null, Object.class);
                    return null;
                }
            });
        } else {
            this.suid = 0L;
            this.fields = NO_FIELDS;
        }
        try {
            this.fieldRefl = getReflector(this.fields, this);
            if (this.deserializeEx == null) {
                if (this.isEnum) {
                    this.deserializeEx = new ExceptionInfo(this.name, "enum type");
                } else if (this.cons == null && !this.isRecord) {
                    this.deserializeEx = new ExceptionInfo(this.name, "no valid constructor");
                }
            }
            if (this.isRecord && this.canonicalCtr == null) {
                this.deserializeEx = new ExceptionInfo(this.name, "record canonical constructor not found");
            } else {
                for (int i = 0; i < this.fields.length; i++) {
                    if (this.fields[i].getField() == null) {
                        this.defaultSerializeEx = new ExceptionInfo(this.name, "unmatched serializable field(s) declared");
                    }
                }
            }
            this.initialized = true;
        } catch (InvalidClassException ex) {
            throw new InternalError(ex);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamClass() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initProxy(Class<?> cl, ClassNotFoundException resolveEx, ObjectStreamClass superDesc) throws InvalidClassException {
        ObjectStreamClass osc = null;
        if (cl != null) {
            osc = lookup(cl, true);
            if (!osc.isProxy) {
                throw new InvalidClassException("cannot bind proxy descriptor to a non-proxy class");
            }
        }
        this.cl = cl;
        this.resolveEx = resolveEx;
        this.superDesc = superDesc;
        this.isProxy = true;
        this.serializable = true;
        this.suid = 0L;
        this.fields = NO_FIELDS;
        if (osc != null) {
            this.localDesc = osc;
            this.name = this.localDesc.name;
            this.externalizable = this.localDesc.externalizable;
            this.writeReplaceMethod = this.localDesc.writeReplaceMethod;
            this.readResolveMethod = this.localDesc.readResolveMethod;
            this.deserializeEx = this.localDesc.deserializeEx;
            this.cons = this.localDesc.cons;
        }
        this.fieldRefl = getReflector(this.fields, this.localDesc);
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initNonProxy(ObjectStreamClass model, Class<?> cl, ClassNotFoundException resolveEx, ObjectStreamClass superDesc) throws InvalidClassException {
        String str;
        long suid = Long.valueOf(model.getSerialVersionUID()).longValue();
        ObjectStreamClass osc = null;
        if (cl != null) {
            osc = lookup(cl, true);
            if (osc.isProxy) {
                throw new InvalidClassException("cannot bind non-proxy descriptor to a proxy class");
            }
            if (model.isEnum != osc.isEnum) {
                if (model.isEnum) {
                    str = "cannot bind enum descriptor to a non-enum class";
                } else {
                    str = "cannot bind non-enum descriptor to an enum class";
                }
                throw new InvalidClassException(str);
            }
            if (model.serializable == osc.serializable && !cl.isArray() && !cl.isRecord() && suid != osc.getSerialVersionUID()) {
                throw new InvalidClassException(osc.name, "local class incompatible: stream classdesc serialVersionUID = " + suid + ", local class serialVersionUID = " + osc.getSerialVersionUID());
            }
            if (!classNamesEqual(model.name, osc.name)) {
                throw new InvalidClassException(osc.name, "local class name incompatible with stream class name \"" + model.name + "\"");
            }
            if (!model.isEnum) {
                if (model.serializable == osc.serializable && model.externalizable != osc.externalizable) {
                    throw new InvalidClassException(osc.name, "Serializable incompatible with Externalizable");
                }
                if (model.serializable != osc.serializable || model.externalizable != osc.externalizable || (!model.serializable && !model.externalizable)) {
                    this.deserializeEx = new ExceptionInfo(osc.name, "class invalid for deserialization");
                }
            }
        }
        this.cl = cl;
        this.resolveEx = resolveEx;
        this.superDesc = superDesc;
        this.name = model.name;
        this.suid = Long.valueOf(suid);
        this.isProxy = $assertionsDisabled;
        this.isEnum = model.isEnum;
        this.serializable = model.serializable;
        this.externalizable = model.externalizable;
        this.hasBlockExternalData = model.hasBlockExternalData;
        this.hasWriteObjectData = model.hasWriteObjectData;
        this.fields = model.fields;
        this.primDataSize = model.primDataSize;
        this.numObjFields = model.numObjFields;
        if (osc != null) {
            this.localDesc = osc;
            this.isRecord = this.localDesc.isRecord;
            this.canonicalCtr = this.localDesc.canonicalCtr;
            this.deserializationCtrs = this.localDesc.deserializationCtrs;
            this.writeObjectMethod = this.localDesc.writeObjectMethod;
            this.readObjectMethod = this.localDesc.readObjectMethod;
            this.readObjectNoDataMethod = this.localDesc.readObjectNoDataMethod;
            this.writeReplaceMethod = this.localDesc.writeReplaceMethod;
            this.readResolveMethod = this.localDesc.readResolveMethod;
            if (this.deserializeEx == null) {
                this.deserializeEx = this.localDesc.deserializeEx;
            }
            this.cons = this.localDesc.cons;
        }
        this.fieldRefl = getReflector(this.fields, this.localDesc);
        this.fields = this.fieldRefl.getFields();
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void readNonProxy(ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.name = in.readUTF();
        this.suid = Long.valueOf(in.readLong());
        this.isProxy = $assertionsDisabled;
        byte flags = in.readByte();
        this.hasWriteObjectData = (flags & 1) != 0;
        this.hasBlockExternalData = (flags & 8) != 0;
        this.externalizable = (flags & 4) != 0;
        boolean sflag = (flags & 2) != 0;
        if (this.externalizable && sflag) {
            throw new InvalidClassException(this.name, "serializable and externalizable flags conflict");
        }
        this.serializable = this.externalizable || sflag;
        this.isEnum = (flags & 16) != 0;
        if (this.isEnum && this.suid.longValue() != 0) {
            throw new InvalidClassException(this.name, "enum descriptor has non-zero serialVersionUID: " + ((Object) this.suid));
        }
        int numFields = in.readShort();
        if (this.isEnum && numFields != 0) {
            throw new InvalidClassException(this.name, "enum descriptor has non-zero field count: " + numFields);
        }
        this.fields = numFields > 0 ? new ObjectStreamField[numFields] : NO_FIELDS;
        for (int i = 0; i < numFields; i++) {
            char tcode = (char) in.readByte();
            String fname = in.readUTF();
            String signature = (tcode == 'L' || tcode == '[') ? in.readTypeString() : new String(new char[]{tcode});
            try {
                this.fields[i] = new ObjectStreamField(fname, signature, $assertionsDisabled);
            } catch (RuntimeException e) {
                throw ((IOException) new InvalidClassException(this.name, "invalid descriptor for field " + fname).initCause(e));
            }
        }
        computeFieldOffsets();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeNonProxy(ObjectOutputStream out) throws IOException {
        out.writeUTF(this.name);
        out.writeLong(getSerialVersionUID());
        byte flags = 0;
        if (this.externalizable) {
            flags = (byte) (0 | 4);
            int protocol = out.getProtocolVersion();
            if (protocol != 1) {
                flags = (byte) (flags | 8);
            }
        } else if (this.serializable) {
            flags = (byte) (0 | 2);
        }
        if (this.hasWriteObjectData) {
            flags = (byte) (flags | 1);
        }
        if (this.isEnum) {
            flags = (byte) (flags | 16);
        }
        out.writeByte(flags);
        out.writeShort(this.fields.length);
        for (int i = 0; i < this.fields.length; i++) {
            ObjectStreamField f = this.fields[i];
            out.writeByte(f.getTypeCode());
            out.writeUTF(f.getName());
            if (!f.isPrimitive()) {
                out.writeTypeString(f.getTypeString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClassNotFoundException getResolveException() {
        return this.resolveEx;
    }

    private final void requireInitialized() {
        if (!this.initialized) {
            throw new InternalError("Unexpected call when not initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void checkDeserialize() throws InvalidClassException {
        requireInitialized();
        if (this.deserializeEx != null) {
            throw this.deserializeEx.newInvalidClassException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void checkSerialize() throws InvalidClassException {
        requireInitialized();
        if (this.serializeEx != null) {
            throw this.serializeEx.newInvalidClassException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void checkDefaultSerialize() throws InvalidClassException {
        requireInitialized();
        if (this.defaultSerializeEx != null) {
            throw this.defaultSerializeEx.newInvalidClassException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamClass getSuperDesc() {
        requireInitialized();
        return this.superDesc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamClass getLocalDesc() {
        requireInitialized();
        return this.localDesc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamField[] getFields(boolean copy) {
        ObjectStreamField[] objectStreamFieldArr = this.fields;
        return copy ? (ObjectStreamField[]) objectStreamFieldArr.clone() : objectStreamFieldArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamField getField(String name, Class<?> type) {
        for (int i = 0; i < this.fields.length; i++) {
            ObjectStreamField f = this.fields[i];
            if (f.getName().equals(name)) {
                if (type == null || (type == Object.class && !f.isPrimitive())) {
                    return f;
                }
                Class<?> ftype = f.getType();
                if (ftype != null && type.isAssignableFrom(ftype)) {
                    return f;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isProxy() {
        requireInitialized();
        return this.isProxy;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isEnum() {
        requireInitialized();
        return this.isEnum;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isRecord() {
        requireInitialized();
        return this.isRecord;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isExternalizable() {
        requireInitialized();
        return this.externalizable;
    }

    boolean isSerializable() {
        requireInitialized();
        return this.serializable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasBlockExternalData() {
        requireInitialized();
        return this.hasBlockExternalData;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasWriteObjectData() {
        requireInitialized();
        return this.hasWriteObjectData;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isInstantiable() {
        requireInitialized();
        if (this.cons != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasWriteObjectMethod() {
        requireInitialized();
        if (this.writeObjectMethod != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasReadObjectMethod() {
        requireInitialized();
        if (this.readObjectMethod != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasReadObjectNoDataMethod() {
        requireInitialized();
        if (this.readObjectNoDataMethod != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasWriteReplaceMethod() {
        requireInitialized();
        if (this.writeReplaceMethod != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasReadResolveMethod() {
        requireInitialized();
        if (this.readResolveMethod != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object newInstance() throws InstantiationException, InvocationTargetException, UnsupportedOperationException {
        requireInitialized();
        if (this.cons != null) {
            try {
                return this.cons.newInstance(new Object[0]);
            } catch (IllegalAccessException ex) {
                throw new InternalError(ex);
            }
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void invokeWriteObject(Object obj, ObjectOutputStream out) throws IOException, UnsupportedOperationException {
        requireInitialized();
        if (this.writeObjectMethod != null) {
            try {
                this.writeObjectMethod.invoke(obj, out);
                return;
            } catch (IllegalAccessException ex) {
                throw new InternalError(ex);
            } catch (InvocationTargetException ex2) {
                Throwable th = ex2.getTargetException();
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                throwMiscException(th);
                return;
            }
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void invokeReadObject(Object obj, ObjectInputStream in) throws ClassNotFoundException, IOException, UnsupportedOperationException {
        requireInitialized();
        if (this.readObjectMethod != null) {
            try {
                this.readObjectMethod.invoke(obj, in);
                return;
            } catch (IllegalAccessException ex) {
                throw new InternalError(ex);
            } catch (InvocationTargetException ex2) {
                Throwable th = ex2.getTargetException();
                if (th instanceof ClassNotFoundException) {
                    throw ((ClassNotFoundException) th);
                }
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                throwMiscException(th);
                return;
            }
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void invokeReadObjectNoData(Object obj) throws IOException, UnsupportedOperationException {
        requireInitialized();
        if (this.readObjectNoDataMethod != null) {
            try {
                this.readObjectNoDataMethod.invoke(obj, null);
                return;
            } catch (IllegalAccessException ex) {
                throw new InternalError(ex);
            } catch (InvocationTargetException ex2) {
                Throwable th = ex2.getTargetException();
                if (th instanceof ObjectStreamException) {
                    throw ((ObjectStreamException) th);
                }
                throwMiscException(th);
                return;
            }
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object invokeWriteReplace(Object obj) throws IOException, UnsupportedOperationException {
        requireInitialized();
        if (this.writeReplaceMethod != null) {
            try {
                return this.writeReplaceMethod.invoke(obj, null);
            } catch (IllegalAccessException ex) {
                throw new InternalError(ex);
            } catch (InvocationTargetException ex2) {
                Throwable th = ex2.getTargetException();
                if (th instanceof ObjectStreamException) {
                    throw ((ObjectStreamException) th);
                }
                throwMiscException(th);
                throw new InternalError(th);
            }
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object invokeReadResolve(Object obj) throws IOException, UnsupportedOperationException {
        requireInitialized();
        if (this.readResolveMethod != null) {
            try {
                return this.readResolveMethod.invoke(obj, null);
            } catch (IllegalAccessException ex) {
                throw new InternalError(ex);
            } catch (InvocationTargetException ex2) {
                Throwable th = ex2.getTargetException();
                if (th instanceof ObjectStreamException) {
                    throw ((ObjectStreamException) th);
                }
                throwMiscException(th);
                throw new InternalError(th);
            }
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ClassDataSlot {
        final ObjectStreamClass desc;
        final boolean hasData;

        ClassDataSlot(ObjectStreamClass desc, boolean hasData) {
            this.desc = desc;
            this.hasData = hasData;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClassDataSlot[] getClassDataLayout() throws InvalidClassException {
        if (this.dataLayout == null) {
            this.dataLayout = getClassDataLayout0();
        }
        return this.dataLayout;
    }

    private ClassDataSlot[] getClassDataLayout0() throws InvalidClassException {
        ArrayList<ClassDataSlot> slots = new ArrayList<>();
        Class<?> start = this.cl;
        Class<?> end = this.cl;
        while (end != null && Serializable.class.isAssignableFrom(end)) {
            end = end.getSuperclass();
        }
        HashSet<String> oscNames = new HashSet<>(3);
        for (ObjectStreamClass d = this; d != null; d = d.superDesc) {
            if (oscNames.contains(d.name)) {
                throw new InvalidClassException("Circular reference.");
            }
            oscNames.add(d.name);
            String searchName = d.cl != null ? d.cl.getName() : d.name;
            Class<?> match = null;
            Class<?> c = start;
            while (true) {
                if (c == end) {
                    break;
                }
                if (!searchName.equals(c.getName())) {
                    c = c.getSuperclass();
                } else {
                    match = c;
                    break;
                }
            }
            if (match != null) {
                for (Class<?> c2 = start; c2 != match; c2 = c2.getSuperclass()) {
                    slots.add(new ClassDataSlot(lookup(c2, true), $assertionsDisabled));
                }
                start = match.getSuperclass();
            }
            slots.add(new ClassDataSlot(d.getVariantFor(match), true));
        }
        for (Class<?> c3 = start; c3 != end; c3 = c3.getSuperclass()) {
            slots.add(new ClassDataSlot(lookup(c3, true), $assertionsDisabled));
        }
        Collections.reverse(slots);
        return (ClassDataSlot[]) slots.toArray(new ClassDataSlot[slots.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPrimDataSize() {
        return this.primDataSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNumObjFields() {
        return this.numObjFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getPrimFieldValues(Object obj, byte[] buf) {
        this.fieldRefl.getPrimFieldValues(obj, buf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPrimFieldValues(Object obj, byte[] buf) {
        this.fieldRefl.setPrimFieldValues(obj, buf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getObjFieldValues(Object obj, Object[] vals) {
        this.fieldRefl.getObjFieldValues(obj, vals);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setObjFieldValues(Object obj, Object[] vals) {
        this.fieldRefl.setObjFieldValues(obj, vals);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void computeFieldOffsets() throws InvalidClassException {
        this.primDataSize = 0;
        this.numObjFields = 0;
        int firstObjIndex = -1;
        for (int i = 0; i < this.fields.length; i++) {
            ObjectStreamField f = this.fields[i];
            switch (f.getTypeCode()) {
                case 'B':
                case 'Z':
                    int i2 = this.primDataSize;
                    this.primDataSize = i2 + 1;
                    f.setOffset(i2);
                    break;
                case 'C':
                case 'S':
                    f.setOffset(this.primDataSize);
                    this.primDataSize += 2;
                    break;
                case 'D':
                case 'J':
                    f.setOffset(this.primDataSize);
                    this.primDataSize += 8;
                    break;
                case Types.DATALINK /* 70 */:
                case 'I':
                    f.setOffset(this.primDataSize);
                    this.primDataSize += 4;
                    break;
                case 'L':
                case Types.DATE /* 91 */:
                    int i3 = this.numObjFields;
                    this.numObjFields = i3 + 1;
                    f.setOffset(i3);
                    if (firstObjIndex == -1) {
                        firstObjIndex = i;
                        break;
                    } else {
                        break;
                    }
                default:
                    throw new InternalError();
            }
        }
        if (firstObjIndex != -1 && this.numObjFields + firstObjIndex != this.fields.length) {
            throw new InvalidClassException(this.name, "illegal field order");
        }
    }

    private ObjectStreamClass getVariantFor(Class<?> cl) throws InvalidClassException {
        if (this.cl == cl) {
            return this;
        }
        ObjectStreamClass desc = new ObjectStreamClass();
        if (this.isProxy) {
            desc.initProxy(cl, null, this.superDesc);
        } else {
            desc.initNonProxy(this, cl, null, this.superDesc);
        }
        return desc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<?> getExternalizableConstructor(Class<?> cl) {
        try {
            Constructor<?> cons = cl.getDeclaredConstructor(null);
            cons.setAccessible(true);
            if ((1 & cons.getModifiers()) == 0) {
                return null;
            }
            return cons;
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<?> getSerializableConstructor(Class<?> cl) {
        Class<?> initCl = cl;
        while (Serializable.class.isAssignableFrom(initCl)) {
            Class<? super Object> superclass = initCl.getSuperclass();
            initCl = superclass;
            if (superclass == null) {
                return null;
            }
        }
        try {
            Constructor<?> cons = initCl.getDeclaredConstructor(null);
            int mods = cons.getModifiers();
            if ((mods & 2) == 0 && ((mods & 5) != 0 || packageEquals(cl, initCl))) {
                if (cons.getDeclaringClass() != cl) {
                    cons = cons.serializationCopy(cons.getDeclaringClass(), cl);
                }
                cons.setAccessible(true);
                return cons;
            }
            return null;
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MethodHandle canonicalRecordCtr(final Class<?> cls) {
        PrivilegedAction<MethodHandle> pa = new PrivilegedAction() { // from class: java.io.ObjectStreamClass$$ExternalSyntheticLambda3
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ObjectStreamClass.lambda$canonicalRecordCtr$1(Class.this);
            }
        };
        return (MethodHandle) AccessController.doPrivileged(pa);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ MethodHandle lambda$canonicalRecordCtr$1(Class cls) {
        Class<?>[] paramTypes = (Class[]) Arrays.stream(cls.getRecordComponents()).map(new Function() { // from class: java.io.ObjectStreamClass$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((RecordComponent) obj).getType();
            }
        }).toArray(new IntFunction() { // from class: java.io.ObjectStreamClass$$ExternalSyntheticLambda1
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return ObjectStreamClass.lambda$canonicalRecordCtr$0(i);
            }
        });
        try {
            Constructor<?> ctr = cls.getDeclaredConstructor(paramTypes);
            ctr.setAccessible(true);
            return MethodHandles.lookup().unreflectConstructor(ctr);
        } catch (IllegalAccessException | NoSuchMethodException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Class[] lambda$canonicalRecordCtr$0(int x$0) {
        return new Class[x$0];
    }

    MethodHandle getRecordConstructor() {
        return this.canonicalCtr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Method getInheritableMethod(Class<?> cl, String name, Class<?>[] argTypes, Class<?> returnType) {
        Method meth = null;
        Class<?> defCl = cl;
        while (true) {
            if (defCl == null) {
                break;
            }
            try {
                meth = defCl.getDeclaredMethod(name, argTypes);
                break;
            } catch (NoSuchMethodException e) {
                defCl = defCl.getSuperclass();
            }
        }
        if (meth == null || meth.getReturnType() != returnType) {
            return null;
        }
        meth.setAccessible(true);
        int mods = meth.getModifiers();
        if ((mods & 1032) != 0) {
            return null;
        }
        if ((mods & 5) != 0) {
            return meth;
        }
        if ((mods & 2) != 0) {
            if (cl == defCl) {
                return meth;
            }
            return null;
        }
        if (packageEquals(cl, defCl)) {
            return meth;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Method getPrivateMethod(Class<?> cl, String name, Class<?>[] argTypes, Class<?> returnType) {
        try {
            Method meth = cl.getDeclaredMethod(name, argTypes);
            meth.setAccessible(true);
            int mods = meth.getModifiers();
            if (meth.getReturnType() != returnType || (mods & 8) != 0 || (mods & 2) == 0) {
                return null;
            }
            return meth;
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private static boolean packageEquals(Class<?> cl1, Class<?> cl2) {
        if (cl1.getClassLoader() == cl2.getClassLoader() && getPackageName(cl1).equals(getPackageName(cl2))) {
            return true;
        }
        return $assertionsDisabled;
    }

    private static String getPackageName(Class<?> cl) {
        String s = cl.getName();
        int i = s.lastIndexOf(91);
        if (i >= 0) {
            s = s.substring(i + 2);
        }
        int i2 = s.lastIndexOf(46);
        return i2 >= 0 ? s.substring(0, i2) : String.EMPTY;
    }

    private static boolean classNamesEqual(String name1, String name2) {
        return name1.substring(name1.lastIndexOf(46) + 1).equals(name2.substring(name2.lastIndexOf(46) + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getClassSignature(Class<?> cl) {
        StringBuilder sbuf = new StringBuilder();
        while (cl.isArray()) {
            sbuf.append('[');
            cl = cl.getComponentType();
        }
        if (cl.isPrimitive()) {
            if (cl == Integer.TYPE) {
                sbuf.append('I');
            } else if (cl == Byte.TYPE) {
                sbuf.append('B');
            } else if (cl == Long.TYPE) {
                sbuf.append('J');
            } else if (cl == Float.TYPE) {
                sbuf.append('F');
            } else if (cl == Double.TYPE) {
                sbuf.append('D');
            } else if (cl == Short.TYPE) {
                sbuf.append('S');
            } else if (cl == Character.TYPE) {
                sbuf.append('C');
            } else if (cl == Boolean.TYPE) {
                sbuf.append('Z');
            } else if (cl == Void.TYPE) {
                sbuf.append('V');
            } else {
                throw new InternalError();
            }
        } else {
            sbuf.append('L' + cl.getName().replace('.', '/') + ';');
        }
        return sbuf.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMethodSignature(Class<?>[] paramTypes, Class<?> retType) {
        StringBuilder sbuf = new StringBuilder();
        sbuf.append('(');
        for (Class<?> cls : paramTypes) {
            sbuf.append(getClassSignature(cls));
        }
        sbuf.append(')');
        sbuf.append(getClassSignature(retType));
        return sbuf.toString();
    }

    private static void throwMiscException(Throwable th) throws IOException {
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        IOException ex = new IOException("unexpected exception type");
        ex.initCause(th);
        throw ex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ObjectStreamField[] getSerialFields(Class<?> cl) throws InvalidClassException {
        ObjectStreamField[] fields;
        if (cl.isRecord()) {
            ObjectStreamField[] fields2 = getDefaultSerialFields(cl);
            Arrays.sort(fields2);
            return fields2;
        }
        if (Serializable.class.isAssignableFrom(cl) && !Externalizable.class.isAssignableFrom(cl) && !Proxy.isProxyClass(cl) && !cl.isInterface()) {
            ObjectStreamField[] fields3 = getDeclaredSerialFields(cl);
            if (fields3 != null) {
                fields = fields3;
            } else {
                fields = getDefaultSerialFields(cl);
            }
            Arrays.sort(fields);
            return fields;
        }
        return NO_FIELDS;
    }

    private static ObjectStreamField[] getDeclaredSerialFields(Class<?> cl) throws InvalidClassException {
        ObjectStreamField[] serialPersistentFields2 = null;
        try {
            Field f = cl.getDeclaredField("serialPersistentFields");
            if ((f.getModifiers() & 26) == 26) {
                f.setAccessible(true);
                serialPersistentFields2 = (ObjectStreamField[]) f.get(null);
            }
        } catch (Exception e) {
        }
        if (serialPersistentFields2 == null) {
            return null;
        }
        if (serialPersistentFields2.length == 0) {
            return NO_FIELDS;
        }
        ObjectStreamField[] boundFields = new ObjectStreamField[serialPersistentFields2.length];
        Set<String> fieldNames = new HashSet<>(serialPersistentFields2.length);
        for (int i = 0; i < serialPersistentFields2.length; i++) {
            ObjectStreamField spf = serialPersistentFields2[i];
            String fname = spf.getName();
            if (fieldNames.contains(fname)) {
                throw new InvalidClassException("multiple serializable fields named " + fname);
            }
            fieldNames.add(fname);
            try {
                Field f2 = cl.getDeclaredField(fname);
                if (f2.getType() == spf.getType() && (f2.getModifiers() & 8) == 0) {
                    boundFields[i] = new ObjectStreamField(f2, spf.isUnshared(), true);
                }
            } catch (NoSuchFieldException e2) {
            }
            if (boundFields[i] == null) {
                boundFields[i] = new ObjectStreamField(fname, spf.getType(), spf.isUnshared());
            }
        }
        return boundFields;
    }

    private static ObjectStreamField[] getDefaultSerialFields(Class<?> cl) {
        Field[] clFields = cl.getDeclaredFields();
        ArrayList<ObjectStreamField> list = new ArrayList<>();
        for (int i = 0; i < clFields.length; i++) {
            if ((clFields[i].getModifiers() & 136) == 0) {
                list.add(new ObjectStreamField(clFields[i], $assertionsDisabled, true));
            }
        }
        int size = list.size();
        return size == 0 ? NO_FIELDS : (ObjectStreamField[]) list.toArray(new ObjectStreamField[size]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Long getDeclaredSUID(Class<?> cl) {
        try {
            Field f = cl.getDeclaredField("serialVersionUID");
            if ((f.getModifiers() & 24) == 24) {
                f.setAccessible(true);
                return Long.valueOf(f.getLong(null));
            }
        } catch (Exception e) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long computeDefaultSUID(Class<?> cl) {
        MemberSignature[] methSigs;
        int classMods;
        int i;
        if (!Serializable.class.isAssignableFrom(cl) || Proxy.isProxyClass(cl)) {
            return 0L;
        }
        try {
            ByteArrayOutputStream bout = new ByteArrayOutputStream();
            DataOutputStream dout = new DataOutputStream(bout);
            dout.writeUTF(cl.getName());
            int classMods2 = cl.getModifiers() & 1553;
            Method[] methods = cl.getDeclaredMethods();
            if ((classMods2 & 512) != 0) {
                if (methods.length > 0) {
                    i = classMods2 | 1024;
                } else {
                    i = classMods2 & (-1025);
                }
                classMods2 = i;
            }
            dout.writeInt(classMods2);
            if (!cl.isArray()) {
                Class<?>[] interfaces = cl.getInterfaces();
                String[] ifaceNames = new String[interfaces.length];
                for (int i2 = 0; i2 < interfaces.length; i2++) {
                    ifaceNames[i2] = interfaces[i2].getName();
                }
                Arrays.sort(ifaceNames);
                for (String str : ifaceNames) {
                    dout.writeUTF(str);
                }
            }
            Field[] fields = cl.getDeclaredFields();
            MemberSignature[] fieldSigs = new MemberSignature[fields.length];
            for (int i3 = 0; i3 < fields.length; i3++) {
                fieldSigs[i3] = new MemberSignature(fields[i3]);
            }
            Arrays.sort(fieldSigs, new Comparator<MemberSignature>() { // from class: java.io.ObjectStreamClass.3
                @Override // java.util.Comparator
                public int compare(MemberSignature ms1, MemberSignature ms2) {
                    return ms1.name.compareTo(ms2.name);
                }
            });
            for (MemberSignature sig : fieldSigs) {
                int mods = sig.member.getModifiers() & 223;
                if ((mods & 2) == 0 || (mods & 136) == 0) {
                    dout.writeUTF(sig.name);
                    dout.writeInt(mods);
                    dout.writeUTF(sig.signature);
                }
            }
            boolean inheritStaticInitializer = VMRuntime.getRuntime().getTargetSdkVersion() <= MAX_SDK_TARGET_FOR_CLINIT_UIDGEN_WORKAROUND;
            boolean warnIncompatibleSUIDChange = $assertionsDisabled;
            if (hasStaticInitializer(cl, inheritStaticInitializer)) {
                if (inheritStaticInitializer && !hasStaticInitializer(cl, $assertionsDisabled)) {
                    warnIncompatibleSUIDChange = true;
                }
                dout.writeUTF("<clinit>");
                dout.writeInt(8);
                dout.writeUTF("()V");
            }
            Constructor<?>[] cons = cl.getDeclaredConstructors();
            MemberSignature[] consSigs = new MemberSignature[cons.length];
            for (int i4 = 0; i4 < cons.length; i4++) {
                consSigs[i4] = new MemberSignature(cons[i4]);
            }
            Arrays.sort(consSigs, new Comparator<MemberSignature>() { // from class: java.io.ObjectStreamClass.4
                @Override // java.util.Comparator
                public int compare(MemberSignature ms1, MemberSignature ms2) {
                    return ms1.signature.compareTo(ms2.signature);
                }
            });
            int i5 = 0;
            while (i5 < consSigs.length) {
                MemberSignature sig2 = consSigs[i5];
                int mods2 = sig2.member.getModifiers() & 3391;
                if ((mods2 & 2) != 0) {
                    classMods = classMods2;
                } else {
                    dout.writeUTF("<init>");
                    dout.writeInt(mods2);
                    classMods = classMods2;
                    dout.writeUTF(sig2.signature.replace('/', '.'));
                }
                i5++;
                classMods2 = classMods;
            }
            MemberSignature[] methSigs2 = new MemberSignature[methods.length];
            for (int i6 = 0; i6 < methods.length; i6++) {
                methSigs2[i6] = new MemberSignature(methods[i6]);
            }
            Arrays.sort(methSigs2, new Comparator<MemberSignature>() { // from class: java.io.ObjectStreamClass.5
                @Override // java.util.Comparator
                public int compare(MemberSignature ms1, MemberSignature ms2) {
                    int comp = ms1.name.compareTo(ms2.name);
                    if (comp == 0) {
                        return ms1.signature.compareTo(ms2.signature);
                    }
                    return comp;
                }
            });
            int i7 = 0;
            while (i7 < methSigs2.length) {
                MemberSignature sig3 = methSigs2[i7];
                int mods3 = sig3.member.getModifiers() & 3391;
                if ((mods3 & 2) != 0) {
                    methSigs = methSigs2;
                } else {
                    dout.writeUTF(sig3.name);
                    dout.writeInt(mods3);
                    methSigs = methSigs2;
                    dout.writeUTF(sig3.signature.replace('/', '.'));
                }
                i7++;
                methSigs2 = methSigs;
            }
            dout.flush();
            MessageDigest md = MessageDigest.getInstance("SHA");
            byte[] hashBytes = md.digest(bout.toByteArray());
            long hash = 0;
            char c = '\b';
            int i8 = Math.min(hashBytes.length, 8) - 1;
            while (i8 >= 0) {
                hash = (hash << c) | (hashBytes[i8] & Character.DIRECTIONALITY_UNDEFINED);
                i8--;
                dout = dout;
                md = md;
                c = '\b';
            }
            if (warnIncompatibleSUIDChange) {
                suidCompatibilityListener.warnDefaultSUIDTargetVersionDependent(cl, hash);
            }
            return hash;
        } catch (IOException ex) {
            throw new InternalError(ex);
        } catch (NoSuchAlgorithmException ex2) {
            throw new SecurityException(ex2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class MemberSignature {
        public final Member member;
        public final String name;
        public final String signature;

        public MemberSignature(Field field) {
            this.member = field;
            this.name = field.getName();
            this.signature = ObjectStreamClass.getClassSignature(field.getType());
        }

        public MemberSignature(Constructor<?> cons) {
            this.member = cons;
            this.name = cons.getName();
            this.signature = ObjectStreamClass.getMethodSignature(cons.getParameterTypes(), Void.TYPE);
        }

        public MemberSignature(Method meth) {
            this.member = meth;
            this.name = meth.getName();
            this.signature = ObjectStreamClass.getMethodSignature(meth.getParameterTypes(), meth.getReturnType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class FieldReflector {
        private static final Unsafe unsafe = Unsafe.getUnsafe();
        private final ObjectStreamField[] fields;
        private final int numPrimFields;
        private final int[] offsets;
        private final long[] readKeys;
        private final char[] typeCodes;
        private final Class<?>[] types;
        private final long[] writeKeys;

        FieldReflector(ObjectStreamField[] fields) {
            long key;
            this.fields = fields;
            int nfields = fields.length;
            this.readKeys = new long[nfields];
            this.writeKeys = new long[nfields];
            this.offsets = new int[nfields];
            this.typeCodes = new char[nfields];
            ArrayList<Class<?>> typeList = new ArrayList<>();
            Set<Long> usedKeys = new HashSet<>();
            for (int i = 0; i < nfields; i++) {
                ObjectStreamField f = fields[i];
                Field rf = f.getField();
                if (rf == null) {
                    key = -1;
                } else {
                    key = unsafe.objectFieldOffset(rf);
                }
                this.readKeys[i] = key;
                this.writeKeys[i] = usedKeys.add(Long.valueOf(key)) ? key : -1L;
                this.offsets[i] = f.getOffset();
                this.typeCodes[i] = f.getTypeCode();
                if (!f.isPrimitive()) {
                    typeList.add(rf != null ? rf.getType() : null);
                }
            }
            int i2 = typeList.size();
            this.types = (Class[]) typeList.toArray(new Class[i2]);
            this.numPrimFields = nfields - this.types.length;
        }

        ObjectStreamField[] getFields() {
            return this.fields;
        }

        void getPrimFieldValues(Object obj, byte[] buf) {
            if (obj == null) {
                throw new NullPointerException();
            }
            for (int i = 0; i < this.numPrimFields; i++) {
                long key = this.readKeys[i];
                int off = this.offsets[i];
                switch (this.typeCodes[i]) {
                    case 'B':
                        buf[off] = unsafe.getByte(obj, key);
                        break;
                    case 'C':
                        Bits.putChar(buf, off, unsafe.getChar(obj, key));
                        break;
                    case 'D':
                        Bits.putDouble(buf, off, unsafe.getDouble(obj, key));
                        break;
                    case Types.DATALINK /* 70 */:
                        Bits.putFloat(buf, off, unsafe.getFloat(obj, key));
                        break;
                    case 'I':
                        Bits.putInt(buf, off, unsafe.getInt(obj, key));
                        break;
                    case 'J':
                        Bits.putLong(buf, off, unsafe.getLong(obj, key));
                        break;
                    case 'S':
                        Bits.putShort(buf, off, unsafe.getShort(obj, key));
                        break;
                    case 'Z':
                        Bits.putBoolean(buf, off, unsafe.getBoolean(obj, key));
                        break;
                    default:
                        throw new InternalError();
                }
            }
        }

        void setPrimFieldValues(Object obj, byte[] buf) {
            if (obj == null) {
                throw new NullPointerException();
            }
            for (int i = 0; i < this.numPrimFields; i++) {
                long key = this.writeKeys[i];
                if (key != -1) {
                    int off = this.offsets[i];
                    switch (this.typeCodes[i]) {
                        case 'B':
                            unsafe.putByte(obj, key, buf[off]);
                            break;
                        case 'C':
                            unsafe.putChar(obj, key, Bits.getChar(buf, off));
                            break;
                        case 'D':
                            unsafe.putDouble(obj, key, Bits.getDouble(buf, off));
                            break;
                        case Types.DATALINK /* 70 */:
                            unsafe.putFloat(obj, key, Bits.getFloat(buf, off));
                            break;
                        case 'I':
                            unsafe.putInt(obj, key, Bits.getInt(buf, off));
                            break;
                        case 'J':
                            unsafe.putLong(obj, key, Bits.getLong(buf, off));
                            break;
                        case 'S':
                            unsafe.putShort(obj, key, Bits.getShort(buf, off));
                            break;
                        case 'Z':
                            unsafe.putBoolean(obj, key, Bits.getBoolean(buf, off));
                            break;
                        default:
                            throw new InternalError();
                    }
                }
            }
        }

        void getObjFieldValues(Object obj, Object[] vals) {
            if (obj == null) {
                throw new NullPointerException();
            }
            for (int i = this.numPrimFields; i < this.fields.length; i++) {
                switch (this.typeCodes[i]) {
                    case 'L':
                    case Types.DATE /* 91 */:
                        vals[this.offsets[i]] = unsafe.getObject(obj, this.readKeys[i]);
                    default:
                        throw new InternalError();
                }
            }
        }

        void setObjFieldValues(Object obj, Object[] vals) {
            if (obj == null) {
                throw new NullPointerException();
            }
            for (int i = this.numPrimFields; i < this.fields.length; i++) {
                long key = this.writeKeys[i];
                if (key != -1) {
                    switch (this.typeCodes[i]) {
                        case 'L':
                        case Types.DATE /* 91 */:
                            Object val = vals[this.offsets[i]];
                            if (val != null && !this.types[i - this.numPrimFields].isInstance(val)) {
                                Field f = this.fields[i].getField();
                                throw new ClassCastException("cannot assign instance of " + val.getClass().getName() + " to field " + f.getDeclaringClass().getName() + "." + f.getName() + " of type " + f.getType().getName() + " in instance of " + obj.getClass().getName());
                            }
                            unsafe.putObject(obj, key, val);
                            break;
                            break;
                        default:
                            throw new InternalError();
                    }
                }
            }
        }
    }

    private static FieldReflector getReflector(ObjectStreamField[] fields, ObjectStreamClass localDesc) throws InvalidClassException {
        Class<?> cl;
        if (localDesc == null || fields.length <= 0) {
            cl = null;
        } else {
            cl = localDesc.cl;
        }
        processQueue(Caches.reflectorsQueue, Caches.reflectors);
        FieldReflectorKey key = new FieldReflectorKey(cl, fields, Caches.reflectorsQueue);
        Reference<?> ref = Caches.reflectors.get(key);
        Object entry = null;
        if (ref != null) {
            entry = ref.get();
        }
        EntryFuture future = null;
        if (entry == null) {
            EntryFuture newEntry = new EntryFuture();
            Reference<?> newRef = new SoftReference<>(newEntry);
            do {
                if (ref != null) {
                    Caches.reflectors.remove(key, ref);
                }
                ref = Caches.reflectors.putIfAbsent(key, newRef);
                if (ref != null) {
                    entry = ref.get();
                }
                if (ref == null) {
                    break;
                }
            } while (entry == null);
            if (entry == null) {
                future = newEntry;
            }
        }
        if (entry instanceof FieldReflector) {
            return (FieldReflector) entry;
        }
        if (entry instanceof EntryFuture) {
            entry = ((EntryFuture) entry).get();
        } else if (entry == null) {
            try {
                Object entry2 = new FieldReflector(matchFields(fields, localDesc));
                entry = entry2;
            } catch (Throwable th) {
                entry = th;
            }
            future.set(entry);
            Caches.reflectors.put(key, new SoftReference(entry));
        }
        if (entry instanceof FieldReflector) {
            return (FieldReflector) entry;
        }
        if (entry instanceof InvalidClassException) {
            throw ((InvalidClassException) entry);
        }
        if (entry instanceof RuntimeException) {
            throw ((RuntimeException) entry);
        }
        if (entry instanceof Error) {
            throw ((Error) entry);
        }
        throw new InternalError("unexpected entry: " + entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class FieldReflectorKey extends WeakReference<Class<?>> {
        private final int hash;
        private final boolean nullClass;
        private final String sigs;

        FieldReflectorKey(Class<?> cl, ObjectStreamField[] fields, ReferenceQueue<Class<?>> queue) {
            super(cl, queue);
            this.nullClass = cl == null ? true : ObjectStreamClass.$assertionsDisabled;
            StringBuilder sbuf = new StringBuilder();
            for (ObjectStreamField f : fields) {
                sbuf.append(f.getName()).append(f.getSignature());
            }
            this.sigs = sbuf.toString();
            this.hash = System.identityHashCode(cl) + this.sigs.hashCode();
        }

        public int hashCode() {
            return this.hash;
        }

        public boolean equals(Object obj) {
            Class<?> referent;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FieldReflectorKey)) {
                return ObjectStreamClass.$assertionsDisabled;
            }
            FieldReflectorKey other = (FieldReflectorKey) obj;
            if (!this.nullClass ? !((referent = get()) == null || referent != other.get()) : other.nullClass) {
                if (this.sigs.equals(other.sigs)) {
                    return true;
                }
            }
            return ObjectStreamClass.$assertionsDisabled;
        }
    }

    private static ObjectStreamField[] matchFields(ObjectStreamField[] fields, ObjectStreamClass localDesc) throws InvalidClassException {
        ObjectStreamField[] localFields = localDesc != null ? localDesc.fields : NO_FIELDS;
        ObjectStreamField[] matches = new ObjectStreamField[fields.length];
        for (int i = 0; i < fields.length; i++) {
            ObjectStreamField f = fields[i];
            ObjectStreamField m = null;
            for (ObjectStreamField lf : localFields) {
                if (f.getName().equals(lf.getName()) && f.getSignature().equals(lf.getSignature())) {
                    if (lf.getField() != null) {
                        m = new ObjectStreamField(lf.getField(), lf.isUnshared(), $assertionsDisabled);
                    } else {
                        m = new ObjectStreamField(lf.getName(), lf.getSignature(), lf.isUnshared());
                    }
                }
            }
            if (m == null) {
                m = new ObjectStreamField(f.getName(), f.getSignature(), $assertionsDisabled);
            }
            m.setOffset(f.getOffset());
            matches[i] = m;
        }
        return matches;
    }

    private static long getConstructorId(Class<?> clazz) {
        int targetSdkVersion = VMRuntime.getRuntime().getTargetSdkVersion();
        if (targetSdkVersion > 0 && targetSdkVersion <= 24) {
            System.logE("WARNING: ObjectStreamClass.getConstructorId(Class<?>) is private API andwill be removed in a future Android release.");
            return 1189998819991197253L;
        }
        throw new UnsupportedOperationException("ObjectStreamClass.getConstructorId(Class<?>) is not supported on SDK " + targetSdkVersion);
    }

    private static Object newInstance(Class<?> clazz, long constructorId) {
        int targetSdkVersion = VMRuntime.getRuntime().getTargetSdkVersion();
        if (targetSdkVersion > 0 && targetSdkVersion <= 24) {
            System.logE("WARNING: ObjectStreamClass.newInstance(Class<?>, long) is private API andwill be removed in a future Android release.");
            return Unsafe.getUnsafe().allocateInstance(clazz);
        }
        throw new UnsupportedOperationException("ObjectStreamClass.newInstance(Class<?>, long) is not supported on SDK " + targetSdkVersion);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void processQueue(ReferenceQueue<Class<?>> queue, ConcurrentMap<? extends WeakReference<Class<?>>, ?> map) {
        while (true) {
            Reference<? extends Class<?>> ref = queue.poll();
            if (ref != null) {
                map.remove(ref);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class WeakClassKey extends WeakReference<Class<?>> {
        private final int hash;

        /* JADX INFO: Access modifiers changed from: package-private */
        public WeakClassKey(Class<?> cl, ReferenceQueue<Class<?>> refQueue) {
            super(cl, refQueue);
            this.hash = System.identityHashCode(cl);
        }

        public int hashCode() {
            return this.hash;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WeakClassKey)) {
                return ObjectStreamClass.$assertionsDisabled;
            }
            Object referent = get();
            if (referent == null || referent != ((WeakClassKey) obj).get()) {
                return ObjectStreamClass.$assertionsDisabled;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class DeserializationConstructorsCache extends ConcurrentHashMap<Key, MethodHandle> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int MAX_SIZE = 10;
        private Key.Impl first;
        private Key.Impl last;

        DeserializationConstructorsCache() {
            super(2);
        }

        MethodHandle get(ObjectStreamField[] fields) {
            return get(new Key.Lookup(fields));
        }

        synchronized MethodHandle putIfAbsentAndGet(ObjectStreamField[] fields, MethodHandle mh) {
            Key.Impl key = new Key.Impl(fields);
            MethodHandle oldMh = putIfAbsent(key, mh);
            if (oldMh != null) {
                return oldMh;
            }
            if (this.last == null) {
                this.first = key;
                this.last = key;
            } else {
                this.last.next = key;
                this.last = key;
            }
            if (size() > 10) {
                remove(this.first);
                this.first = this.first.next;
                if (this.first == null) {
                    this.last = null;
                }
            }
            return mh;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        static abstract class Key {
            abstract String fieldName(int i);

            abstract Class<?> fieldType(int i);

            abstract int length();

            Key() {
            }

            public final int hashCode() {
                int n = length();
                int h = 0;
                for (int i = 0; i < n; i++) {
                    h = (h * 31) + fieldType(i).hashCode();
                }
                for (int i2 = 0; i2 < n; i2++) {
                    h = (h * 31) + fieldName(i2).hashCode();
                }
                return h;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Key)) {
                    return DeserializationConstructorsCache.$assertionsDisabled;
                }
                Key other = (Key) obj;
                int n = length();
                if (n != other.length()) {
                    return DeserializationConstructorsCache.$assertionsDisabled;
                }
                for (int i = 0; i < n; i++) {
                    if (fieldType(i) != other.fieldType(i)) {
                        return DeserializationConstructorsCache.$assertionsDisabled;
                    }
                }
                for (int i2 = 0; i2 < n; i2++) {
                    if (!fieldName(i2).equals(other.fieldName(i2))) {
                        return DeserializationConstructorsCache.$assertionsDisabled;
                    }
                }
                return true;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
            public static final class Lookup extends Key {
                final ObjectStreamField[] fields;

                Lookup(ObjectStreamField[] fields) {
                    this.fields = fields;
                }

                @Override // java.io.ObjectStreamClass.DeserializationConstructorsCache.Key
                int length() {
                    return this.fields.length;
                }

                @Override // java.io.ObjectStreamClass.DeserializationConstructorsCache.Key
                String fieldName(int i) {
                    return this.fields[i].getName();
                }

                @Override // java.io.ObjectStreamClass.DeserializationConstructorsCache.Key
                Class<?> fieldType(int i) {
                    return this.fields[i].getType();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
            public static final class Impl extends Key {
                final String[] fieldNames;
                final Class<?>[] fieldTypes;
                Impl next;

                Impl(ObjectStreamField[] fields) {
                    this.fieldNames = new String[fields.length];
                    this.fieldTypes = new Class[fields.length];
                    for (int i = 0; i < fields.length; i++) {
                        this.fieldNames[i] = fields[i].getName();
                        this.fieldTypes[i] = fields[i].getType();
                    }
                }

                @Override // java.io.ObjectStreamClass.DeserializationConstructorsCache.Key
                int length() {
                    return this.fieldNames.length;
                }

                @Override // java.io.ObjectStreamClass.DeserializationConstructorsCache.Key
                String fieldName(int i) {
                    return this.fieldNames[i];
                }

                @Override // java.io.ObjectStreamClass.DeserializationConstructorsCache.Key
                Class<?> fieldType(int i) {
                    return this.fieldTypes[i];
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class RecordSupport {
        private static final Map<Class<?>, MethodHandle> PRIM_VALUE_EXTRACTORS;

        RecordSupport() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static MethodHandle deserializationCtr(ObjectStreamClass desc) {
            MethodHandle mh = desc.deserializationCtr;
            if (mh != null) {
                return mh;
            }
            MethodHandle mh2 = desc.deserializationCtrs.get(desc.getFields(ObjectStreamClass.$assertionsDisabled));
            if (mh2 != null) {
                desc.deserializationCtr = mh2;
                return mh2;
            }
            try {
                final Class<?> cls = desc.forClass();
                Objects.requireNonNull(cls);
                PrivilegedExceptionAction<RecordComponent[]> pa = new PrivilegedExceptionAction() { // from class: java.io.ObjectStreamClass$RecordSupport$$ExternalSyntheticLambda0
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() {
                        return Class.this.getRecordComponents();
                    }
                };
                RecordComponent[] recordComponents = (RecordComponent[]) AccessController.doPrivileged(pa);
                MethodHandle mh3 = desc.getRecordConstructor();
                MethodHandle mh4 = mh3.asType(mh3.type().changeReturnType(Object.class));
                MethodHandle mh5 = MethodHandles.dropArguments(mh4, mh4.type().parameterCount(), (Class<?>[]) new Class[]{byte[].class, Object[].class});
                for (int i = recordComponents.length - 1; i >= 0; i--) {
                    String name = recordComponents[i].getName();
                    Class<?> type = recordComponents[i].getType();
                    MethodHandle combiner = streamFieldExtractor(name, type, desc);
                    mh5 = MethodHandles.foldArguments(mh5, i, combiner);
                }
                MethodHandle putIfAbsentAndGet = desc.deserializationCtrs.putIfAbsentAndGet(desc.getFields(ObjectStreamClass.$assertionsDisabled), mh5);
                desc.deserializationCtr = putIfAbsentAndGet;
                return putIfAbsentAndGet;
            } catch (PrivilegedActionException e) {
                throw new InternalError(e.getCause());
            }
        }

        private static int numberPrimValues(ObjectStreamClass desc) {
            ObjectStreamField[] fields = desc.getFields();
            int primValueCount = 0;
            for (int i = 0; i < fields.length && fields[i].isPrimitive(); i++) {
                primValueCount++;
            }
            return primValueCount;
        }

        private static MethodHandle streamFieldExtractor(String pName, Class<?> pType, ObjectStreamClass desc) {
            ObjectStreamField[] fields = desc.getFields(ObjectStreamClass.$assertionsDisabled);
            for (int i = 0; i < fields.length; i++) {
                ObjectStreamField f = fields[i];
                String fName = f.getName();
                if (fName.equals(pName)) {
                    Class<?> fType = f.getField().getType();
                    if (!pType.isAssignableFrom(fType)) {
                        throw new InternalError(fName + " unassignable, pType:" + ((Object) pType) + ", fType:" + ((Object) fType));
                    }
                    if (f.isPrimitive()) {
                        MethodHandle mh = PRIM_VALUE_EXTRACTORS.get(fType);
                        if (mh == null) {
                            throw new InternalError("Unexpected type: " + ((Object) fType));
                        }
                        MethodHandle mh2 = MethodHandles.dropArguments(MethodHandles.insertArguments(mh, 1, Integer.valueOf(f.getOffset())), 1, (Class<?>[]) new Class[]{Object[].class});
                        if (pType != fType) {
                            return mh2.asType(mh2.type().changeReturnType(pType));
                        }
                        return mh2;
                    }
                    MethodHandle mh3 = MethodHandles.dropArguments(MethodHandles.insertArguments(MethodHandles.arrayElementGetter(Object[].class), 1, Integer.valueOf(i - numberPrimValues(desc))), 0, (Class<?>[]) new Class[]{byte[].class});
                    if (pType != Object.class) {
                        return mh3.asType(mh3.type().changeReturnType(pType));
                    }
                    return mh3;
                }
            }
            return MethodHandles.empty(MethodType.methodType(pType, byte[].class, Object[].class));
        }

        static {
            MethodHandles.Lookup lkp = MethodHandles.lookup();
            try {
                PRIM_VALUE_EXTRACTORS = Map.of(Byte.TYPE, MethodHandles.arrayElementGetter(byte[].class), Short.TYPE, lkp.findStatic(Bits.class, "getShort", MethodType.methodType(Short.TYPE, byte[].class, Integer.TYPE)), Integer.TYPE, lkp.findStatic(Bits.class, "getInt", MethodType.methodType(Integer.TYPE, byte[].class, Integer.TYPE)), Long.TYPE, lkp.findStatic(Bits.class, "getLong", MethodType.methodType(Long.TYPE, byte[].class, Integer.TYPE)), Float.TYPE, lkp.findStatic(Bits.class, "getFloat", MethodType.methodType(Float.TYPE, byte[].class, Integer.TYPE)), Double.TYPE, lkp.findStatic(Bits.class, "getDouble", MethodType.methodType(Double.TYPE, byte[].class, Integer.TYPE)), Character.TYPE, lkp.findStatic(Bits.class, "getChar", MethodType.methodType(Character.TYPE, byte[].class, Integer.TYPE)), Boolean.TYPE, lkp.findStatic(Bits.class, "getBoolean", MethodType.methodType(Boolean.TYPE, byte[].class, Integer.TYPE)));
            } catch (IllegalAccessException | NoSuchMethodException e) {
                throw new InternalError("Can't lookup Bits.getXXX", e);
            }
        }
    }
}
