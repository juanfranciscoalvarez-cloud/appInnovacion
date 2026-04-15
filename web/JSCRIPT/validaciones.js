//valida y devuelve also si el caracter no es válido 
function caracteres(){
// if(!((event.keyCode<65 || event.keyCode>90)||(event.keyCode<97 || event.keyCode >122)||(event.keyCode<164 || event.keyCode >165)||(event.keyCode<32 || event.keyCode >32))) event.returnValue=false
// Ñ ES 241 Y 209
if(!( (event.keyCode ==241 || event.keyCode == 209) || (event.keyCode==32)  || (event.keyCode>=65 && event.keyCode<91)  || (event.keyCode >96 && event.keyCode<123)  ) ) event.returnValue=false
}

function numero(){
if((event.keyCode<48 || event.keyCode>57)) event.returnValue=false
}  

function carnum(){
if((event.keyCode<48 || event.keyCode>57)&&(event.keyCode<97 || event.keyCode >122)&&(event.keyCode<32 || event.keyCode >32)&&(event.keyCode<65 || event.keyCode>90)&&(event.keyCode<97 || event.keyCode >122)) event.returnValue=false
}  

function decimal(){
if((event.keyCode<48 || event.keyCode>57)&&(event.keyCode<46 || event.keyCode >46)) event.returnValue=false
} 

function nomtippac(){
if((event.keyCode<48 || event.keyCode>57)&&(event.keyCode<97 || event.keyCode >122)&&(event.keyCode<32 || event.keyCode >32)&&(event.keyCode<65 || event.keyCode>90)&&(event.keyCode<97 || event.keyCode >122)&&(event.keyCode<36 || event.keyCode >36)&&(event.keyCode<37 || event.keyCode >37)&&(event.keyCode<46 || event.keyCode >46)) event.returnValue=false
}   

function carnumdir(){
if((event.keyCode<45 || event.keyCode>45)&&(event.keyCode<35 || event.keyCode>35)&&(event.keyCode<48 || event.keyCode>57)&&(event.keyCode<97 || event.keyCode >122)&&(event.keyCode<32 || event.keyCode >32)&&(event.keyCode<65 || event.keyCode>90)&&(event.keyCode<97 || event.keyCode >122)) event.returnValue=false
}  

function fecha(){
if((event.keyCode<48 || event.keyCode>57)&&(event.keyCode<47 || event.keyCode >47)) event.returnValue=false
}  

