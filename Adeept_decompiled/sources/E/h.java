package E;

import C0.x;
import K.C;
import K.D;
import K.E;
import K.F;
import K.t;
import U.p;
import android.app.Activity;
import android.content.Context;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h f171d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f172a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f173c;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3) {
        this.f172a = obj;
        this.b = obj2;
        this.f173c = obj3;
    }

    public static h f() {
        if (f171d == null) {
            H.a aVar = new H.a(2);
            J.a aVar2 = new J.a();
            aVar2.f188a = 0;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(aVar2);
            FlutterJNI flutterJNI = new FlutterJNI();
            O.e eVar = new O.e();
            eVar.f353a = false;
            eVar.f356e = flutterJNI;
            eVar.f357f = executorServiceNewCachedThreadPool;
            h hVar = new h();
            hVar.f172a = eVar;
            hVar.b = aVar;
            hVar.f173c = executorServiceNewCachedThreadPool;
            f171d = hVar;
        }
        return f171d;
    }

    public static void h(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public void a(Activity activity) {
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            ((WeakHashMap) this.f173c).put(activity, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public void b(int i2, io.flutter.view.e eVar) {
        ((FlutterJNI) this.b).dispatchSemanticsAction(i2, eVar);
    }

    public void c(int i2, io.flutter.view.e eVar, Serializable serializable) {
        ((FlutterJNI) this.b).dispatchSemanticsAction(i2, eVar, serializable);
    }

    public File d(Context context) {
        ((H.a) this.b).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public boolean e(KeyEvent keyEvent) {
        if (((HashSet) this.b).remove(keyEvent)) {
            return false;
        }
        E[] eArr = (E[]) this.f172a;
        if (eArr.length <= 0) {
            i(keyEvent);
            return true;
        }
        D d2 = new D(this, keyEvent);
        for (E e2 : eArr) {
            e2.a(keyEvent, new C(d2));
        }
        return true;
    }

    public void g(String str, Object obj, T.k kVar) {
        ((U.f) this.f172a).a((String) this.b, ((U.l) this.f173c).b(new A.a(obj, str)), kVar == null ? null : new U.a(1, this, kVar));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    public void i(KeyEvent keyEvent) {
        InputConnection inputConnection;
        io.flutter.plugin.editing.f fVar;
        int selectionStart;
        int selectionEnd;
        int unicodeChar;
        int iMin;
        int iMax;
        F f2 = (F) this.f173c;
        if (f2 != null) {
            io.flutter.plugin.editing.k kVar = ((t) f2).f253k;
            boolean zSendKeyEvent = false;
            if (kVar.b.isAcceptingText() && (inputConnection = kVar.f826j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.c) {
                    io.flutter.plugin.editing.c cVar = (io.flutter.plugin.editing.c) inputConnection;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            zSendKeyEvent = cVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            zSendKeyEvent = cVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            zSendKeyEvent = cVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            zSendKeyEvent = cVar.e(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                            EditorInfo editorInfo = cVar.f783e;
                            if ((editorInfo.inputType & 131072) == 0) {
                                cVar.performEditorAction(editorInfo.imeOptions & 255);
                            } else {
                                fVar = cVar.f782d;
                                selectionStart = Selection.getSelectionStart(fVar);
                                selectionEnd = Selection.getSelectionEnd(fVar);
                                unicodeChar = keyEvent.getUnicodeChar();
                                if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                    iMin = Math.min(selectionStart, selectionEnd);
                                    iMax = Math.max(selectionStart, selectionEnd);
                                    cVar.beginBatchEdit();
                                    if (iMin != iMax) {
                                        fVar.delete(iMin, iMax);
                                    }
                                    fVar.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                    int i2 = iMin + 1;
                                    cVar.setSelection(i2, i2);
                                    cVar.endBatchEdit();
                                }
                            }
                            zSendKeyEvent = true;
                        } else {
                            fVar = cVar.f782d;
                            selectionStart = Selection.getSelectionStart(fVar);
                            selectionEnd = Selection.getSelectionEnd(fVar);
                            unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0) {
                                iMin = Math.min(selectionStart, selectionEnd);
                                iMax = Math.max(selectionStart, selectionEnd);
                                cVar.beginBatchEdit();
                                if (iMin != iMax) {
                                    fVar.delete(iMin, iMax);
                                }
                                fVar.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
                                int i3 = iMin + 1;
                                cVar.setSelection(i3, i3);
                                cVar.endBatchEdit();
                                zSendKeyEvent = true;
                            }
                        }
                    }
                } else {
                    zSendKeyEvent = inputConnection.sendKeyEvent(keyEvent);
                }
            }
            if (zSendKeyEvent) {
                return;
            }
            HashSet hashSet = (HashSet) this.b;
            hashSet.add(keyEvent);
            ((t) f2).getRootView().dispatchKeyEvent(keyEvent);
            if (hashSet.remove(keyEvent)) {
                Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
            }
        }
    }

    public void j(Activity activity, B.l lVar) {
        p0.h.e(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        WeakHashMap weakHashMap = (WeakHashMap) this.f173c;
        try {
            if (lVar.equals((B.l) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (k kVar : ((l) ((x) this.f172a).f115c).b) {
                if (kVar.f180a.equals(activity)) {
                    kVar.f181c = lVar;
                    kVar.b.accept(lVar);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void k(U.k kVar) {
        ((U.f) this.f172a).g((String) this.b, kVar == null ? null : new A.a(14, this, kVar));
    }

    public h(int i2) {
        switch (i2) {
            case 5:
                this.f172a = new ConcurrentLinkedQueue();
                break;
            default:
                H.a aVar = new H.a(1);
                H.a aVar2 = new H.a(0);
                this.f172a = new HashSet();
                this.b = aVar;
                this.f173c = aVar2;
                break;
        }
    }

    public h(U.f fVar, String str) {
        this(fVar, str, p.f444a);
    }

    public h(x xVar) {
        this.f172a = xVar;
        this.b = new ReentrantLock();
        this.f173c = new WeakHashMap();
    }
}
