const {chromium}=require(process.env.PW_PATH),assert=require('assert/strict'),fs=require('fs')
;(async()=>{const b=await chromium.launch({channel:'msedge',headless:true})
try{
const p=await b.newPage({viewport:{width:1440,height:814},offline:true})
const errors=[];p.on('pageerror',e=>errors.push(e.message))
await p.clock.install({time:1000000000000});await p.clock.pauseAt(1000000005000)
await p.goto(require('url').pathToFileURL(require('path').resolve('index.html')).href)
const rows=fs.readFileSync('demo.csv','utf8').trim().split(/\r?\n/).slice(1).map(x=>x.split(',').map(Number))
for(let j=0;j<20;j++){
 await p.keyboard.press('Space')
 for(const row of rows.slice(j%2*9,j%2*9+9)){
 await p.clock.fastForward(1400+row[3]);await p.keyboard.press('Space');await p.clock.fastForward(800-row[3])
 }
 assert.deepEqual(await p.evaluate(()=>[mode,points,locked(),gain]),j%2?['result',571,9,1031]:['result',576,2,0])
 await p.clock.fastForward(5100)
}
assert.deepEqual(errors,[])
assert.deepEqual(await p.evaluate(()=>[mode,completed,rows.length]),['idle',10,180])
console.log('PASS 20 turns / 10 skies / 180 windows, same offline Edge tab, virtual clock, zero page errors')
}finally{await b.close()}})().catch(e=>{console.error(e);process.exitCode=1})
