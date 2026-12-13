package U;

import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public final class i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f441a = new i();

    @Override // U.l
    public ByteBuffer a(String str, String str2) {
        JSONArray jSONArrayPut = new JSONArray().put("error").put(E0.a.z(str)).put(JSONObject.NULL).put(E0.a.z(str2));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objZ = E0.a.z(jSONArrayPut);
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

    @Override // U.l
    public ByteBuffer b(A.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", (String) aVar.f2c);
            jSONObject.put("args", E0.a.z(aVar.f3d));
            Object objZ = E0.a.z(jSONObject);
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
        } catch (JSONException e2) {
            throw new IllegalArgumentException("Invalid JSON", e2);
        }
    }

    @Override // U.l
    public ByteBuffer c(String str, String str2, Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(str).put(E0.a.z(str2)).put(E0.a.z(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objZ = E0.a.z(jSONArrayPut);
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

    @Override // U.l
    public ByteBuffer d(Object obj) {
        JSONArray jSONArrayPut = new JSONArray().put(E0.a.z(obj));
        if (jSONArrayPut == null) {
            return null;
        }
        Object objZ = E0.a.z(jSONArrayPut);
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

    @Override // U.l
    public A.a e(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        try {
            if (byteBuffer == null) {
                objNextValue = null;
            } else {
                try {
                    q.b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(q.c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e2) {
                    throw new IllegalArgumentException("Invalid JSON", e2);
                }
            }
            if (objNextValue instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) objNextValue;
                Object obj2 = jSONObject.get("method");
                Object objOpt = jSONObject.opt("args");
                if (objOpt != JSONObject.NULL) {
                    obj = objOpt;
                }
                if (obj2 instanceof String) {
                    return new A.a(obj, (String) obj2);
                }
            }
            throw new IllegalArgumentException("Invalid method call: " + objNextValue);
        } catch (JSONException e3) {
            throw new IllegalArgumentException("Invalid JSON", e3);
        }
    }

    @Override // U.l
    public Object f(ByteBuffer byteBuffer) {
        Object objNextValue;
        Object obj = null;
        if (byteBuffer == null) {
            objNextValue = null;
        } else {
            try {
                try {
                    q.b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(q.c(byteBuffer));
                    objNextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e2) {
                    throw new IllegalArgumentException("Invalid JSON", e2);
                }
            } catch (JSONException e3) {
                throw new IllegalArgumentException("Invalid JSON", e3);
            }
        }
        if (objNextValue instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) objNextValue;
            if (jSONArray.length() == 1) {
                Object objOpt = jSONArray.opt(0);
                if (objOpt == JSONObject.NULL) {
                    return null;
                }
                return objOpt;
            }
            if (jSONArray.length() == 3) {
                Object obj2 = jSONArray.get(0);
                Object objOpt2 = jSONArray.opt(1);
                Object obj3 = JSONObject.NULL;
                if (objOpt2 == obj3) {
                    objOpt2 = null;
                }
                Object objOpt3 = jSONArray.opt(2);
                if (objOpt3 != obj3) {
                    obj = objOpt3;
                }
                if ((obj2 instanceof String) && (objOpt2 == null || (objOpt2 instanceof String))) {
                    throw new g((String) obj2, (String) objOpt2, obj);
                }
            }
        }
        throw new IllegalArgumentException("Invalid envelope: " + objNextValue);
    }
}
