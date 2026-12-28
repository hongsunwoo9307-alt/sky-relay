'use strict'
function judge(target, lane, ms) {
  if (lane === null) return {label:'Miss',points:0}
  if (target !== lane) return {label:'Wrong lane',points:0}
  const d = Math.abs(ms - 1400)
  if (d > 260) return {label:ms < 1400 ? 'Early':'Late',points:0}
  return {label:d <= 65 ? 'Perfect' : ms < 1400 ? 'Early':'Late',
          points:100-Math.round(d*80/260)}
}
function route(rand=Math.random){
  return Array.from({length:3},()=> {
    const a=[0,1,2]
    for(let i=2;i>0;i--){
      const j=Math.floor(rand()*(i+1))
      ;[a[i],a[j]]=[a[j],a[i]]
    }
    return a
  }).flat()
}
if(typeof module !== 'undefined') module.exports={judge,route}

// null = untouched, zero = locked, signed integer = residual phase in ms.
function resolvePhase(old,d){
  if(old===0 || d===null || Math.abs(d)>260)return old
  if(old===null)return Math.abs(d)<=65?0:d
  const sum=old+d
  if(Math.abs(sum)>=Math.abs(old))return old
  return Math.abs(sum)<=65?0:sum
}
if(typeof module!=='undefined')module.exports.resolvePhase=resolvePhase
