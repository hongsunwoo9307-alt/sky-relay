import csv,hashlib,pathlib,subprocess,sys
p=pathlib.Path
java=sys.argv[1] if len(sys.argv)>1 else 'java'
run=lambda *args:subprocess.check_output([java,'Resonance.java',*args])
print(run().decode().strip())
print(run('demo.csv').decode().strip())
raw=run('--grid')
s=p('index.html').read_text(encoding='utf-8')
js=s[s.index('function resolvePhase'):s.index('</script>')]
a=subprocess.check_output(['node','-e',js+"""
let b=Buffer.alloc(521*523*2),i=0
for(let o=-260;o<=260;o++)for(let t=-261;t<=261;t++){b.writeInt16BE(resolvePhase(o,t),i);i+=2}
process.stdout.write(b)
"""])
assert a==raw and len(a)==544966
print('PASS 272483 Java vs inline JS decisions',hashlib.sha256(a).hexdigest())
