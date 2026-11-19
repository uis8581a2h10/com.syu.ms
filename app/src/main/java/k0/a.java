package k0;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public class a extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f3117b = new RunnableC0064a();

    /* JADX INFO: renamed from: k0.a$a, reason: collision with other inner class name */
    public class RunnableC0064a implements Runnable {
        public RunnableC0064a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.J == 0 && l0.o.f13132g == -1 && pt.f9191a == 0) {
                z.k.s(227, 144, 1, 217);
            }
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8831h = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8834k = 0;
        int i2 = n0.k4.f16508b;
        if (i2 == 112 || i2 == 140) {
            st.z(this.f3117b);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        if (n0.k4.f16508b != 143) {
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = bArr[i2 + i4];
            }
            Y2(Process.DRM_UID, iArr);
        }
    }

    @Override // k0.nt
    public void W2() {
        st.q0(this.f3117b);
    }
}
