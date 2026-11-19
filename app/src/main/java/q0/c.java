package q0;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static synchronized void a(int i2) {
        if (b.f17120a == i2) {
            return;
        }
        b.f17120a = i2;
        b.f17121b.b();
        if (i2 != 1) {
            b.f17121b = new d.a();
        } else {
            b.f17121b = new a();
        }
        b.f17121b.a();
    }
}
