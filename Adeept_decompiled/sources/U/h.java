package U;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f440a = new h();

    @Override // U.j
    public final Object a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            q.b.getClass();
            JSONTokener jSONTokener = new JSONTokener(q.c(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e2) {
            throw new IllegalArgumentException("Invalid JSON", e2);
        }
    }

    @Override // U.j
    public final ByteBuffer b(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objZ = E0.a.z(obj);
        if (objZ instanceof String) {
            q qVar = q.b;
            String strQuote = JSONObject.quote((String) objZ);
            qVar.getClass();
            return q.d(strQuote);
        }
        q qVar2 = q.b;
        String string = objZ.toString();
        qVar2.getClass();
        return q.d(string);
    }
}
