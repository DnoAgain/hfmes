
(function(window,$){

	var fakemr = {};
   
   
    function _showMainDiv() {
        if ($("#_fakeMr_load_mask_div").length == 0) {
            $('body').append(getMaskDiv(), getMessageMainDiv());
        } else {
            $('#_fakeMr_Message_Text,#_fakeMr_load_mask_div').show();
        }
    }
    
    function _showErrorMainDiv() {
        if ($("#_fakeMr_load_mask_div").length == 0) {
            $('body').append(getMaskDiv(), getErrorMainDiv());
        } else {
            $('#_fakeMr_Message_Text,#_fakeMr_load_mask_div').show();
        }
    }
    
    function _showSuccessMainDiv() {
        if ($("#_fakeMr_load_mask_div").length == 0) {
            $('body').append(getMaskDiv(), getMessageMainDiv());
        } else {
            $('#_fakeMr_Message_Text,#_fakeMr_load_mask_div').show();
        }
    }

    
    function _closeWinDiv() {
        $('#_fakeMr_Message_Text,#_fakeMr_load_mask_div').each(function (index, item) {
            $(item).empty().hide();
        });
    }

    fakemr.showSuccessInfo = function (text, closeTime) {
        _showMainDiv();
        $('#_fakeMr_Message_Text').empty().append(getSuccessInfo_TextDiv(text, closeTime));
        var hrefThis = this;
        setTimeout(function () {
            _closeWinDiv();
        }, closeTime);
    };
    
  
    
    fakemr.showMessage = function (text) {
        _showMainDiv();
        $('#_fakeMr_Message_Text').append(getSuccessInfo_TextDiv(text), getMessage_closeButton());
        BindCloseMessageEven();
    };
    
    fakemr.showError = function (text) {
        
       
    	_showErrorMainDiv();
        $('#_fakeMr_Message_Text').append(getError_TextDiv(text), getMessage_closeButton());
        BindCloseMessageEven();
    };
    
    fakemr.showWarning = function (text) {
        _showMainDiv();
        $('#_fakeMr_Message_Text').append(getWarning_TextDiv(text), getMessage_closeButton());
        BindCloseMessageEven();
    };
    
    fakemr.showLatestWarning = function (text) {
        _showMainDiv();
        $('#_fakeMr_Message_Text').html("");
        $('#_fakeMr_Message_Text').append(getWarning_TextDiv(text), getMessage_closeButton());
        BindCloseMessageEven();
    };
    
    fakemr.showDebugMessage = function (text) {
        _showMainDiv();
        text=JSON.stringify(text);
        $('#_fakeMr_Message_Text').append(getDebugInfo_TextDiv(text), getMessage_closeButton());
        BindCloseMessageEven();
    };
    
    
    
    fakemr.showNotify = function (text, closeTime) {
        _showMainDiv();
        $('#_fakeMr_Message_Text').empty().append(getMessage_TextDiv(text, closeTime));
        var hrefThis = this;
        setTimeout(function () {
            _closeWinDiv();
        }, closeTime);
    };
   
    fakemr.showConfirm = function (text, leftButton, rightButton, leftCallback, rightCallback) {
        _showMainDiv();
        $('#_fakeMr_Message_Text').empty().append(getMessage_TextDiv(text), getConfirm_leftButton(leftButton), getConfirm_rightButton(rightButton));
        BindCloseConfirmEven(leftCallback, rightCallback);
    };

    /*调整保存成功栏的DIV,各项*/
    
    function getSuccessInfo_TextDiv(_str) {
    	var _fakeMr_Text = $('<div id="_fakeMr_Text" ><span class="glyphicon glyphicon-ok-circle"></span>' + _str + '</div>');
        var cssStr = { 'background':'#5cb85c','border-color':'#5cb85c','font-size': '30px','font-family':'Microsoft YaHei', 'padding': '50px 0','color':'white','border-radius': '8px 8px 8px 8px' };
        return _fakeMr_Text.css(cssStr);
    }
    
    function getWarning_TextDiv(_str) {
    	
    	
    	/*var _fakeMr_Text = $('<div id="_fakeMr_Text" ><span class="glyphicon glyphicon-hand-right">&nbsp;&nbsp;</span>' + _str + '</div>');
        var cssStr = { 'background':'#f0ad4e','border-color':'#eea236','font-size': '30px','font-family':'Microsoft YaHei', 'padding': '50px 0','color':'white','border-radius': '8px 8px 0 0' };
        return _fakeMr_Text.css(cssStr);*/
    	
    	var proiotUrl=getContextPath()+"/assets/images/proiot.png";
    	var  winDiv= $('<table width="100%" ><tr ><td width="100%" align="right"><img src="'+proiotUrl+ '" width="50px" height="20x" ></td></tr>'+
    			'<tr><td><p id="topLine" ></td></tr>'+
    			'<tr><td><table class="proiot-table-thin" ><tr><td  align="right" width="15%" id="iconTd">'+
    			'<span id="iconImage"  class="glyphicon glyphicon-hand-right proiot-warning">&nbsp;</span></td>'+
    			'<td align="left" width="85%"><div id="_fakeMr_Text" >' + _str + '</div></td></tr></table></td></tr><table>');
        
    	 var cssStr = { 'background':'#FFFFFF','border-color':'#FFFFFF','font-size': '30px','font-family':'Microsoft YaHei', 'padding': '2px 0','color':'red','border-radius': '0px 0px 0 0' };
      
        var titleCss = { 'height':'20px','width':'100%', 'background':'#ffb752','border-color':'#ffb752','font-size': '20px','font-family':'Microsoft YaHei', 'padding': '50px 0','color':'white','border-radius': '8px 8px 0 0' };
       
        
        var iconCss = { 'font-size': '30px','color':"#FFFFFF" };
        
        var topLineCss={"border-bottom":"1px solid #CCCCCC"};
       
        winDiv.find("#_fakeMr_Text").css(cssStr);
        winDiv.find("#iconImage").css(iconCss);
        winDiv.find("#topLine").css(topLineCss);
        return winDiv;
    }
    function getContextPath() {

        var pathName = document.location.pathname;
        var index = pathName.substr(1).indexOf("/");
        var result = pathName.substr(0,index+1);
        return result;
    }
    
    function getRootPath(){  
        //获取当前网址，如： http://localhost:8080/mesyh/share/meun.jsp  
        var curWwwPath=window.document.location.href;  
        //获取主机地址之后的目录，如： uimcardprj/share/meun.jsp  
        var pathName=window.document.location.pathname;  
        var pos=curWwwPath.indexOf(pathName);  
        //获取主机地址，如： http://localhost:8083  
        var localhostPaht=curWwwPath.substring(0,pos);  
        //获取带"/"的项目名，如：/uimcardprj  
        var projectName=pathName.substring(0,pathName.substr(1).indexOf('/')+1);  
        return(localhostPaht+projectName);  
        /**** 返回 http://localhost:8080/mesyh****/
    }  
    function getMessage_TextDiv(_str) {
        var _fakeMr_Text = $('<div id="_fakeMr_Text">' + _str + '</div>');
        var cssStr = { 'font-size': '40px','font-family':'Microsoft YaHei', 'padding': '12px 0' };
        return _fakeMr_Text.css(cssStr);
    }
    
    function getError_TextDiv(_str) {
        var _fakeMr_Text = $('<div id="_fakeMr_Text" ><span class="glyphicon glyphicon-warning-sign">&nbsp;&nbsp;</span>' + _str + '</div>');
        var cssStr = { 'background':'#f0ad4e','border-color':'#f0ad4e','font-size': '30px','font-family':'Microsoft YaHei', 'padding': '12px 0','color':'white','border-radius': '8px 8px 0 0 ' };
        return _fakeMr_Text.css(cssStr);
    }
    
    function getDebugInfo_TextDiv(_str) {
    	var _fakeMr_Text = $('<div id="_fakeMr_Text" ><span class=" glyphicon glyphicon-wrench"></span>' + _str + '</div>');
        var cssStr = { 'background':'#FFFFFF','border-color':'#46b8da','font-size': '16px','font-family':'Microsoft YaHei', 'padding': '50px 0','color':'#000000','border-radius': '8px 8px 8px 8px' };
        return _fakeMr_Text.css(cssStr);
    }

   
    function BindCloseMessageEven() {
        $("#_fakeMr_close").click(function () {
            _closeWinDiv();
        });
    }

   
    function BindCloseConfirmEven(leftCallback, rightCallback) {
        $("#_fakeMr_Confirm_leftButton").click(function () {
            _closeWinDiv();
            (leftCallback && typeof(leftCallback) === "function") && leftCallback();
        });
        $("#_fakeMr_Confirm_rightButton").click(function () {
            _closeWinDiv();
            (rightCallback && typeof(rightCallback) === "function") && rightCallback();
        });
    }

   
    function getMessage_closeButton() {
        var _fakeMr_closeButton = $('<a id="_fakeMr_close"></a>');
        var cssStr = {
            'font-size': '20px'
        };
        var pDom = $('<p>').css({
            'border-top': '1px solid #CCCCCC',
            'line-height': '40px'
        }).text("关闭");
        return _fakeMr_closeButton.css(cssStr).append(pDom);
    }

   
    function getConfirm_leftButton(_str) {
        var _fakeMr_Confirm_leftButton = $('<a id="_fakeMr_Confirm_leftButton">' + '</a>');
        var cssStr = {
            'font-size': '20px',
            'float': 'right',
            'border-left': '1px solid #CCCCCC',
            'width': '49%',
			'border-top': '1px solid #CCCCCC',
            'line-height': '40px'
        };
        var pDom = $('<p>').css({
            'line-height': '40px'
        }).text(_str);
        return _fakeMr_Confirm_leftButton.css(cssStr).append(pDom);
    }

    
    function getConfirm_rightButton(_str) {
        var _fakeMr_Confirm_rightButton = $('<a id="_fakeMr_Confirm_rightButton">' + '</a>');
        var cssStr = {
            'font-size': '20px',
            'float': 'right',
            'width': '49%',
			'border-top': '1px solid #CCCCCC',
            'line-height': '40px'
        };
        var pDom = $('<p>').css({
            'line-height': '40px'
        }).text(_str);
        return _fakeMr_Confirm_rightButton.css(cssStr).append(pDom);
    }

    /*成功存后的信息通知DIV*/
    function getMessageMainDiv() {
        var _fakeMr_Message_Text = $('<div id="_fakeMr_Message_Text"></div>');
        var cssStr = {
        	
            'background': '#FFFFFF',
            'border-radius': '8px',
            'left': '50%',
            'position': 'fixed',
            'top': '50%',
            'width': '40%',
            'margin-left': '-20%',
            'text-align': 'center',
            "box-sizing": "content-box",
            'z-index': '999999999'
        };
        return _fakeMr_Message_Text.css(cssStr);
    }
    

   
    function getErrorMainDiv() {
        var _fakeMr_Message_Text = $('<div id="_fakeMr_Message_Text"></div>');
        var cssStr = {
        	
        	'background': '#FFFFFF',
            'border-radius': '8px',
            'left': '50%',
            'position': 'fixed',
            'top': '50%',
            'width': '40%',
            'margin-left': '-20%',
            'text-align': 'center',
            "box-sizing": "content-box",
            'z-index': '999999999'
        };
        return _fakeMr_Message_Text.css(cssStr);
    }

    
    function getMaskDiv() {
        var _maskDiv = $('<div id="_fakeMr_load_mask_div"></div>');
        return _maskDiv.css({
            'display': 'block',
            'position': 'fixed',
            'width': '100%',
            'height': '100%',
            'background-color': '#000000',
            'top': '0',
            'left': '0',
            'opacity': '.6',
            'z-index': '999999998'
        }).click(function () {
            _closeWinDiv();
        });
    }

    $(function () {
        var dev = location.href.indexOf("?dev") > 0;
        var str = "\u0076\u0065\u0072\u0073\u0069\u006f\u006e\u003a\u0031\u002e\u0030\u002c\u4f5c\u8005\u003a\u90cf\u9ad8\u9633\u0028\u0046\u0061\u006b\u0065\u004d\u0072\u0029\u002c\u0051\u0051\u003a\u0031\u0031\u0037\u0034\u0035\u0034\u0030\u0035\u535a\u5ba2\u003a\u0068\u0074\u0074\u0070\u003a\u002f\u002f\u006d\u0079\u002e\u006f\u0073\u0063\u0068\u0069\u006e\u0061\u002e\u006e\u0065\u0074\u002f\u006a\u0067\u0079";
//        $('body').attr("Plug_Alert_Message_Author_Info", str);
        if (dev) {
            var enStr = "\u203b\u0041\u0075\u0074\u0068\u006f\u0072\u003a\u0046\u0061\u006b\u0065\u004d\u0072\u203b\u0020\u0025\u0063\u0048\u0069\u002c\u0020\u0048\u0065\u006c\u006c\u006f\u0020\u0065\u0076\u0065\u0072\u0079\u006f\u006e\u0065\u003a\u0020\u0049\u0020\u0061\u006d\u0020\u0046\u0061\u006b\u0065\u004d\u0072\u0020\u0074\u0068\u0065\u0020\u0073\u0069\u0074\u0065\u0020\u0049\u0020\u0064\u0065\u0076\u0065\u006c\u006f\u0070\u0065\u0064\u0020\u0075\u0073\u0069\u006e\u0067\u0020\u0074\u0068\u0065\u0020\u006d\u0065\u0073\u0073\u0061\u0067\u0065\u0020\u0062\u006f\u0078\u0020\u0070\u006c\u0075\u0067\u0069\u006e\u002c\u0020\u0076\u0065\u0072\u0073\u0069\u006f\u006e\u0020\u0031\u002e\u0030\u0020\u004d\u0079\u0020\u0062\u006c\u006f\u0067\u003a\u0068\u0074\u0074\u0070\u003a\u002f\u002f\u006d\u0079\u002e\u006f\u0073\u0063\u0068\u0069\u006e\u0061\u002e\u006e\u0065\u0074\u002f\u006a\u0067\u0079";
            if (window.console && window.console.log) {
//                console.log(enStr, "color:green");
            }
        }
    });
	
	window.Message = fakemr
})(window,jQuery);
