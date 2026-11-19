package o;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static f f16699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f16700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Object f16701p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f16702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f16706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f16707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f16708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16714m;

    public static f b() {
        synchronized (f16701p) {
            int i2 = f16700o;
            if (i2 <= 0) {
                return new f();
            }
            f fVar = f16699n;
            f16699n = fVar.f16702a;
            fVar.f16702a = null;
            fVar.f16703b = false;
            f16700o = i2 - 1;
            return fVar;
        }
    }

    public final void a() {
        this.f16704c = null;
        this.f16705d = null;
        this.f16706e = null;
        this.f16707f = null;
        this.f16708g = null;
        this.f16709h = 0;
        this.f16710i = 0;
        this.f16711j = 0;
        this.f16712k = 0;
        this.f16713l = 0;
        this.f16714m = 0;
    }

    public void c() {
        if (this.f16703b) {
            throw new IllegalStateException("Already recycled.");
        }
        synchronized (f16701p) {
            a();
            int i2 = f16700o;
            if (i2 < 10) {
                this.f16702a = f16699n;
                this.f16703b = true;
                f16699n = this;
                f16700o = i2 + 1;
            }
        }
    }
}
