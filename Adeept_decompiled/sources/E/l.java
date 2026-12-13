package E;

import C0.x;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import f0.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class l implements C.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile l f182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f183d = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f184a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    public l(j jVar) {
        this.f184a = jVar;
        if (jVar != null) {
            jVar.h(new x(1, this));
        }
    }

    @Override // C.a
    public final void a(B.i iVar) {
        synchronized (f183d) {
            try {
                if (this.f184a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (k kVar : this.b) {
                    if (kVar.b == iVar) {
                        arrayList.add(kVar);
                    }
                }
                this.b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((k) it.next()).f180a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.b;
                    if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((k) it2.next()).f180a.equals(activity)) {
                                }
                            }
                        }
                    }
                    j jVar = this.f184a;
                    if (jVar != null) {
                        jVar.f(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // C.a
    public final void b(Context context, p019r.e eVar, B.i iVar) {
        Object next;
        WindowManager.LayoutParams attributes;
        p008e0.g gVar = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        m mVar = m.b;
        if (activity != null) {
            ReentrantLock reentrantLock = f183d;
            reentrantLock.lock();
            try {
                j jVar = this.f184a;
                if (jVar == null) {
                    iVar.accept(new B.l(mVar));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.b;
                boolean z2 = false;
                if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((k) it.next()).f180a.equals(activity)) {
                            z2 = true;
                            break;
                        }
                    }
                }
                k kVar = new k(activity, eVar, iVar);
                copyOnWriteArrayList.add(kVar);
                if (z2) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(((k) next).f180a));
                    k kVar2 = (k) next;
                    B.l lVar = kVar2 != null ? kVar2.f181c : null;
                    if (lVar != null) {
                        kVar.f181c = lVar;
                        kVar.b.accept(lVar);
                    }
                } else {
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        jVar.g(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new i(jVar, activity));
                    }
                }
                reentrantLock.unlock();
                gVar = p008e0.g.f676a;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (gVar == null) {
            iVar.accept(new B.l(mVar));
        }
    }
}
