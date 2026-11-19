package q1;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17129c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17131e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17127a = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17130d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17132f = false;

    public b(int i2, int i3) {
        this.f17128b = -1;
        this.f17129c = -1;
        this.f17131e = 3;
        this.f17129c = i2;
        this.f17128b = i2;
        this.f17131e = i3;
    }

    public void a() {
        this.f17127a = -1;
        this.f17132f = this.f17128b != -1;
        this.f17128b = -1;
        this.f17130d = 0;
    }

    public void b(int i2) {
        this.f17127a = this.f17128b;
        this.f17132f = true;
        this.f17128b = i2;
        this.f17130d = 0;
    }

    public int c() {
        return this.f17127a;
    }

    public int d() {
        return this.f17128b;
    }

    public boolean e() {
        return this.f17132f;
    }

    public boolean f(int i2) {
        return this.f17128b == i2;
    }

    public int g(int i2) {
        int i3 = this.f17128b;
        if (i3 != i2) {
            if (i2 == this.f17129c) {
                int i4 = this.f17130d + 1;
                this.f17130d = i4;
                if (i4 >= this.f17131e) {
                    this.f17130d = 0;
                }
            } else {
                this.f17130d = 1;
                this.f17129c = i2;
            }
            i2 = i3;
        } else {
            this.f17130d = 0;
        }
        boolean z2 = i2 != i3;
        this.f17132f = z2;
        if (z2) {
            this.f17127a = i3;
            this.f17128b = i2;
        }
        return i2;
    }

    public void h(int i2) {
        this.f17127a = this.f17128b;
        this.f17129c = i2;
        this.f17128b = i2;
    }

    public String toString() {
        return "Marker: [ mValue : " + this.f17128b + " tmpValue : " + this.f17129c + " mCount : " + this.f17130d + " passingGrade: " + this.f17131e + " ]";
    }
}
