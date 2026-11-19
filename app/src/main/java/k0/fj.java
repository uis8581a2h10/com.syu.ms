package k0;

import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class fj extends nt {
    public static int a3(int i2) {
        int i3 = i2 / 12;
        if (i3 > 10) {
            return 15;
        }
        return i3;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 114) {
            u0.d.R2(a3(bArr[i2 + 8] & 255));
            u0.d.S2(a3(bArr[i2 + 9] & 255));
            u0.d.T2(a3(bArr[i2 + 10] & 255));
            u0.d.U2(a3(bArr[i2 + 11] & 255));
            return;
        }
        if (b2 != 115) {
            return;
        }
        int i4 = i2 + 8;
        if ((bArr[i4] & 128) == 128) {
            u0.d.A3(((bArr[i4] & 127) * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        } else {
            u0.d.A3(0);
        }
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
