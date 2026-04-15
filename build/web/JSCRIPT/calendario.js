function Fecha(form) 
{
  timeA=new Date(form.yyyy.options[form.yyyy.selectedIndex].text,form.mm.options[form.mm.selectedIndex].value,1);
  timeDifference=timeA-86400000;
  timeB=new Date(timeDifference);
  var daysInMonth=timeB.getDate();
  for(var i=0;i<form.dd.length;i++) 
    form.dd.options[i]=null;
  for(var i=0;i<daysInMonth;i++) 
  {
    form.dd.options[i]=new Option(i+1);
	form.dd.options[i].value=i+1;
  }
}

function RetFec(f)
{
  f.fec.value=f.dd.options[f.dd.selectedIndex].text+'/'+f.mm.options[f.mm.selectedIndex].value+'/'+f.yyyy.options[f.yyyy.selectedIndex].text
}

function LlenarYYYY(form)
{
  hoy=new Date();
  hoy=hoy.getYear();
  for(i=hoy,j=0;i>(hoy-50);i--,j++)
  {
    form.yyyy.options[j]=new Option(i);
	form.yyyy.options[j].value=i;
  }
  Fecha(form);
}



