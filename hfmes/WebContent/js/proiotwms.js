function myFunction()
{
document.getElementById("demo").innerHTML="My First JavaScript Function";
}

function displayFrozenStatus(cellvalue, options, rowObject){
	if(cellvalue==false)return "正常";
	if(cellvalue==true)return "<font color='red'>冻结</font>";
	
	return "";
}


function displayWmsType(cellvalue, options, rowObject){
	if(cellvalue==100)return "点对点";
	if(cellvalue==1)return "待贴LCD";
	if(cellvalue==2)return "待组LCD";
	if(cellvalue==3)return "空Tray";
	if(cellvalue==15)return "背光LED空盘暂存";
	if(cellvalue==4)return "空车";
	if(cellvalue==5)return "F1材料";
	if(cellvalue==6)return "背光材料";
	if(cellvalue==7)return "待后段LCD";
	if(cellvalue==8)return "待贴LCD/空盘";
	if(cellvalue==9)return "材料/空车";
	if(cellvalue==10)return "材料/空车/空Tray";
	if(cellvalue==11)return "蓝色空盘暂存";
	if(cellvalue==12)return "蓝色空盘";
	if(cellvalue==20)return "电梯位";
	if(cellvalue==13)return "背光空盘";
	if(cellvalue==14)return "绿色空盘暂存";
	if(cellvalue==30)return "离开清洗房空盘";
	if(cellvalue==31)return "进入清洗房空盘";
	if(cellvalue==41)return "待贴进返修";
	if(cellvalue==42)return "待组进返修";
	if(cellvalue==43)return "返修去待组";
	if(cellvalue==44)return "返修去待贴";
	return "";
}

function displayCellInUse(cellvalue, options, rowObject){
	if(cellvalue==0)return "停用";
	if(cellvalue==1)return "启用";
	return "";
}

function displayCellStatus(cellvalue, options, rowObject){
	if(cellvalue==0)return "空闲";
	if(cellvalue==1)return "占用";
	if(cellvalue==2)return "预定进";
	if(cellvalue==3)return "预定出";
	return "";
}

function displayAgvTaskStatus(cellvalue, options, rowObject){
	if(cellvalue==0)return "新建";
	if(cellvalue==1)return "就绪";
	if(cellvalue==2)return "已下发";
	if(cellvalue==3)return "在运行";
	if(cellvalue==4)return "已取货";
	if(cellvalue==5)return "暂停";
	if(cellvalue==6)return "已完成";
	if(cellvalue==7)return "已取消";
	
	
}
