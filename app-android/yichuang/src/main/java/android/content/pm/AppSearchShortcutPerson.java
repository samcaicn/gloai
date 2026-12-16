package android.content.pm;

import android.app.Person;
import android.app.appsearch.AppSearchSchema;
import android.app.appsearch.GenericDocument;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.graphics.drawable.Icon;
import android.net.UriCodec;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class AppSearchShortcutPerson extends GenericDocument {
    private static final String KEY_ICON = "icon";
    public static final String SCHEMA_TYPE = "ShortcutPerson";
    private static final String KEY_NAME = "name";
    private static final String KEY_KEY = "key";
    private static final String KEY_IS_BOT = "isBot";
    private static final String KEY_IS_IMPORTANT = "isImportant";
    public static final AppSearchSchema SCHEMA = new AppSearchSchema.Builder(SCHEMA_TYPE).addProperty(new AppSearchSchema.StringPropertyConfig.Builder(KEY_NAME).setCardinality(2).setTokenizerType(0).setIndexingType(0).build()).addProperty(new AppSearchSchema.StringPropertyConfig.Builder(KEY_KEY).setCardinality(2).setTokenizerType(0).setIndexingType(0).build()).addProperty(new AppSearchSchema.BooleanPropertyConfig.Builder(KEY_IS_BOT).setCardinality(3).build()).addProperty(new AppSearchSchema.BooleanPropertyConfig.Builder(KEY_IS_IMPORTANT).setCardinality(3).build()).addProperty(new AppSearchSchema.BytesPropertyConfig.Builder("icon").setCardinality(2).build()).build();

    public AppSearchShortcutPerson(GenericDocument document) {
        super(document);
    }

    public static AppSearchShortcutPerson instance(Person person) {
        String id;
        Objects.requireNonNull(person);
        if (person.getUri() != null) {
            id = person.getUri();
        } else {
            id = UUID.randomUUID().toString();
        }
        return new Builder(id).setName(person.getName()).setKey(person.getKey()).setIsBot(person.isBot()).setIsImportant(person.isImportant()).setIcon(transformToByteArray(person.getIcon())).build();
    }

    public Person toPerson() {
        String uri;
        try {
            uri = UriCodec.decode(getId(), false, StandardCharsets.UTF_8, true);
        } catch (IllegalArgumentException e) {
            uri = null;
        }
        return new Person.Builder().setName(getPropertyString(KEY_NAME)).setUri(uri).setKey(getPropertyString(KEY_KEY)).setBot(getPropertyBoolean(KEY_IS_BOT)).setImportant(getPropertyBoolean(KEY_IS_IMPORTANT)).setIcon(transformToIcon(getPropertyBytes("icon"))).build();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Builder extends GenericDocument.Builder<Builder> {
        public Builder(String id) {
            super(InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, id, AppSearchShortcutPerson.SCHEMA_TYPE);
        }

        public Builder setName(CharSequence name) {
            if (name != null) {
                setPropertyString(AppSearchShortcutPerson.KEY_NAME, name.toString());
            }
            return this;
        }

        public Builder setKey(String key) {
            if (key != null) {
                setPropertyString(AppSearchShortcutPerson.KEY_KEY, key);
            }
            return this;
        }

        public Builder setIsBot(boolean isBot) {
            setPropertyBoolean(AppSearchShortcutPerson.KEY_IS_BOT, isBot);
            return this;
        }

        public Builder setIsImportant(boolean isImportant) {
            setPropertyBoolean(AppSearchShortcutPerson.KEY_IS_IMPORTANT, isImportant);
            return this;
        }

        public Builder setIcon(byte[] icon) {
            if (icon != null) {
                setPropertyBytes("icon", icon);
            }
            return this;
        }

        @Override // android.app.appsearch.GenericDocument.Builder
        public AppSearchShortcutPerson build() {
            return new AppSearchShortcutPerson(super.build());
        }
    }

    private static byte[] transformToByteArray(Icon icon) {
        if (icon == null) {
            return null;
        }
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            try {
                icon.writeToStream(baos);
                byte[] byteArray = baos.toByteArray();
                baos.close();
                return byteArray;
            } finally {
            }
        } catch (IOException e) {
            return null;
        }
    }

    private Icon transformToIcon(byte[] icon) {
        if (icon == null) {
            return null;
        }
        try {
            ByteArrayInputStream bais = new ByteArrayInputStream(icon);
            try {
                Icon createFromStream = Icon.createFromStream(bais);
                bais.close();
                return createFromStream;
            } finally {
            }
        } catch (IOException e) {
            return null;
        }
    }
}
