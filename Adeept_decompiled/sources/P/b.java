package P;

import K.C0005b;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlutterMutatorsStack f361a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0005b f366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f367h;

    public b(Activity activity, float f2, C0005b c0005b) {
        super(activity, null);
        this.b = f2;
        this.f366g = c0005b;
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f361a.getFinalMatrix());
        float f2 = this.b;
        matrix.preScale(1.0f / f2, 1.0f / f2);
        matrix.postTranslate(-this.f362c, -this.f363d);
        return matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        Iterator<Path> it = this.f361a.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f362c, -this.f363d);
            canvas.clipPath(path);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0005b c0005b = this.f366g;
        if (c0005b == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i2 = this.f362c;
            this.f364e = i2;
            int i3 = this.f363d;
            this.f365f = i3;
            matrix.postTranslate(i2, i3);
        } else if (action != 2) {
            matrix.postTranslate(this.f362c, this.f363d);
        } else {
            matrix.postTranslate(this.f364e, this.f365f);
            this.f364e = this.f362c;
            this.f365f = this.f363d;
        }
        c0005b.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        a aVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (aVar = this.f367h) != null) {
            this.f367h = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f367h == null) {
            a aVar2 = new a(onFocusChangeListener, this);
            this.f367h = aVar2;
            viewTreeObserver2.addOnGlobalFocusChangeListener(aVar2);
        }
    }
}
