package l0;

import k0.pt;

/* JADX INFO: loaded from: classes2.dex */
public class g extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f13085c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f13086d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f13087e = 200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static byte[] f13088f = new byte[201];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static byte[] f13089g = new byte[201];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f13090h;

    public static int g() {
        int i2 = f13085c;
        int i3 = f13086d;
        if (i2 > i3) {
            i3 += f13087e;
        }
        return i3 - i2;
    }

    public static byte h(int i2) {
        return f13088f[(f13085c + i2) % f13087e];
    }

    public static void i() {
        f13085c = 0;
        f13086d = 0;
    }

    @Override // l0.a
    public void b(byte[] bArr) {
        super.b(bArr);
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        for (byte b2 : bArr) {
            byte[] bArr2 = f13088f;
            int i2 = f13086d;
            int i3 = i2 + 1;
            f13086d = i3;
            bArr2[i2] = b2;
            if (i3 >= f13087e) {
                f13086d = 0;
            }
        }
        pt.f9197d.U2(bArr, 0, bArr.length);
    }

    @Override // l0.a
    public void f(int... iArr) {
    }
}
