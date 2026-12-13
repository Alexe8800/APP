package io.flutter.plugin.platform;

import android.app.Activity;
import android.hardware.display.VirtualDisplay;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v f894i = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f895a;
    public final Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VirtualDisplay f901h;

    public y(Activity activity, a aVar, VirtualDisplay virtualDisplay, g gVar, h hVar, k kVar, int i2) {
        this.b = activity;
        this.f896c = aVar;
        this.f899f = hVar;
        this.f900g = kVar;
        this.f898e = i2;
        this.f901h = virtualDisplay;
        this.f897d = activity.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(activity, this.f901h.getDisplay(), gVar, aVar, i2, kVar);
        this.f895a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final View a() {
        SingleViewPresentation singleViewPresentation = this.f895a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }
}
