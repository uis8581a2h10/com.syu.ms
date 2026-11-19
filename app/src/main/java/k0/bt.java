package k0;

import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class bt extends nt {
    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        if ((((bArr[i2] << 8) & 65280) | (bArr[i2 + 1] & 255)) != 21845) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "re---->:2222 ==   " + o1.b0.d(bArr, i2, i3));
        o1.x.C(pt.f9201f, 1049, new int[]{23, bArr[i2 + 2], bArr[i2 + 3], bArr[i2 + 4], bArr[i2 + 5], bArr[i2 + 6]}, null, null);
    }

    @Override // k0.nt
    public void W2() {
    }
}
