#!/usr/bin/env bash
# Replaces the Item Interactions jar embedded in the built Easy Shulker Boxes jar with the fork build from ../ItemInteractions
# (the fork adds the "+" indicator and the LeivurUI config screen). The jar is rewritten in place, so build/libs holds a single release jar.
# Usage: scripts/embed-item-interactions.sh [esb-jar] [ii-fork-jar]
set -euo pipefail
here=$(cd "$(dirname "$0")/.." && pwd)
esb=${1:-$(ls -t "$here"/Fabric/build/libs/easyshulkerboxes-v*+fabric.jar | head -1)}
ii=${2:-$(ls -t "$here"/../ItemInteractions/Fabric/build/libs/iteminteractions-v*+fabric.jar | grep -v -- '-sources\|-javadoc' | head -1)}
out="$esb.tmp"
python3 -I - "$esb" "$ii" "$out" <<'PY'
import sys, zipfile
esb, ii, out = sys.argv[1:]
with zipfile.ZipFile(esb) as src, zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as dst:
    for item in src.infolist():
        if item.filename.startswith("META-INF/jars/iteminteractions-fabric") and item.filename.endswith(".jar"):
            dst.write(ii, item.filename)
        else:
            dst.writestr(item, src.read(item.filename))
print(out)
PY
mv "$out" "$esb"
echo "$esb"
