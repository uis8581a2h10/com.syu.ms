package h;

import android.net.ProxyProperties;
import o1.s0;
import w0.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2467e;

    public a(int i2, int i3) {
        this.f2463a = -1;
        this.f2464b = 65536;
        this.f2466d = 0;
        this.f2467e = ProxyProperties.LOCAL_EXCL_LIST;
        this.f2465c = i2;
        this.f2466d = i3;
    }

    public int a() {
        return this.f2465c;
    }

    public void b(String str) {
        if (s0.j(str, this.f2467e)) {
            this.f2467e = str;
            f.I(14, this.f2464b, str);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return super.equals(obj);
        }
        a aVar = (a) obj;
        return this.f2464b == aVar.f2464b && this.f2465c == aVar.a();
    }

    public int hashCode() {
        return ("Station_id:" + this.f2464b).hashCode();
    }

    public String toString() {
        return "Station: { index : " + this.f2463a + " id : " + this.f2464b + " freq: " + this.f2465c + " rds: " + this.f2467e + "  strength: " + this.f2466d + "}";
    }

    public a(a aVar) {
        this.f2463a = -1;
        this.f2464b = 65536;
        this.f2466d = 0;
        this.f2467e = ProxyProperties.LOCAL_EXCL_LIST;
        this.f2464b = aVar.f2464b;
        this.f2463a = aVar.f2463a;
        this.f2465c = aVar.f2465c;
        this.f2466d = aVar.f2466d;
        this.f2467e = aVar.f2467e;
    }
}
