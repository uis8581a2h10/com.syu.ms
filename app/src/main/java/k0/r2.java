package k0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class r2 extends nt {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9739c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9743g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f9738b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9740d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f9741e = {new int[]{16, 12}, new int[]{17, 2}, new int[]{18, 4}, new int[]{19, 3}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 18}, new int[]{23, 26}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9742f = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f9744h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f9745i = new c(Looper.getMainLooper());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 3, 8);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9747a = false;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r2.this.f9743g != 0) {
                if (u0.b.f17342o == 1) {
                    this.f9747a = true;
                    r2.this.d3();
                } else {
                    if (this.f9747a) {
                        st.f();
                    }
                    this.f9747a = false;
                }
            }
        }
    }

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 0) {
                st.f();
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        if (pt.a()) {
            st.A(this.f9742f);
        }
        this.f9738b.a();
        a3(this.f9738b.b(1, 0));
        u0.c.f17374f.a(this.f9744h, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 != 1) {
            if (b2 == 2 && pt.a()) {
                int i4 = bArr[i2 + 2] & 255;
                this.f9740d = i4;
                int i5 = 0;
                while (true) {
                    iArr = this.f9741e;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    int i6 = this.f9740d;
                    if (i6 == iArr[i5][0]) {
                        if (i6 == 0) {
                            break;
                        }
                        this.f9739c = i5;
                        break;
                    }
                    i5++;
                }
                if (i4 != 0) {
                    if (i5 < iArr.length) {
                        l0.b0.l0(iArr[i5][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i7 = this.f9739c;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f9739c = 255;
                    return;
                }
            }
            return;
        }
        int i8 = i2 + 2;
        int i9 = bArr[i8] & 255;
        int i10 = i2 + 3;
        int i11 = bArr[i10] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i9 = bArr[i10] & 255;
            i11 = bArr[i8] & 255;
        }
        if (i9 == 0) {
            st.z0(27, -2);
        } else if (i9 == 254) {
            st.z0(27, -1);
        } else if (i9 != 255) {
            st.z0(27, i9);
        } else {
            st.z0(27, -3);
        }
        if (i11 == 0) {
            st.z0(28, -2);
        } else if (i11 == 254) {
            st.z0(28, -1);
        } else if (i11 != 255) {
            st.z0(28, i11);
        } else {
            st.z0(28, -3);
        }
        int i12 = bArr[i2 + 4] & 255;
        if (i12 > 7) {
            i12 = 7;
        }
        st.z0(21, i12);
        byte b3 = bArr[i2 + 5];
        st.z0(19, (b3 >> 4) & 1);
        st.z0(20, (b3 >> 5) & 1);
        st.z0(16, (b3 >> 2) & 1);
        st.z0(65, (b3 >> 3) & 1);
        st.z0(12, (b3 >> 1) & 1);
        st.z0(11, (b3 >> 0) & 1);
        byte b4 = bArr[i2 + 6];
        st.z0(13, (b4 >> 7) & 1);
        st.z0(10, (b4 >> 4) & 1);
        st.z0(14, (b4 >> 6) & 1);
        st.z0(55, (b4 >> 5) & 1);
        if (pt.a()) {
            l0.f0.d(bArr[i2 + 7]);
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f9742f);
        this.f9738b.j();
        u0.c.f17374f.d(this.f9744h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            a3(iArr[0] != 0 ? 1 : 0);
        }
    }

    public final void a3(int i2) {
        this.f9743g = i2;
        st.z0(98, i2);
        int iB = this.f9738b.b(1, 0);
        int i3 = this.f9743g;
        if (iB != i3) {
            this.f9738b.g(1, i3);
        }
    }

    public final void d3() {
        this.f9745i.removeMessages(0);
    }
}
