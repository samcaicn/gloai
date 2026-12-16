package javax.sql;

import java.sql.SQLException;
import java.util.EventObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ConnectionEvent extends EventObject {
    static final long serialVersionUID = -4843217645290030002L;
    private SQLException ex;

    public ConnectionEvent(PooledConnection con) {
        super(con);
        this.ex = null;
    }

    public ConnectionEvent(PooledConnection con, SQLException ex) {
        super(con);
        this.ex = null;
        this.ex = ex;
    }

    public SQLException getSQLException() {
        return this.ex;
    }
}
