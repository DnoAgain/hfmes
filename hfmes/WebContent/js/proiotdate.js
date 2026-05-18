function myFunction()
{
document.getElementById("demo").innerHTML="My First JavaScript Function";
}

function getDispalyTime(mm){
	if(mm<=0)return "";
	mm=mm/1000;
	var t="";
	d=0;
	d=Math.floor(mm/(24*60*60));
	if(d>1)t=d+ "D";
	mm=mm%(24*60*60);
	h=0;
	h=Math.floor(mm/(60*60));
	if(h>0)t=t+h+"H";
	mm=mm%(60*60);
	m=Math.floor(mm/60);
	if(m>0)t=t+m+"m";
	mm=Math.floor(mm%60);
	if(mm>0)t=t+mm+"s";
	return t;
}
