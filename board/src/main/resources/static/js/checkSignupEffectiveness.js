const userIdSector = document.getElementById('userLoginId');
const idmessageDivSector = document.getElementById('idMessage');

userIdSector.addEventListener('blur', async () =>{//클릭이 되고 다른 곳을 클릭하는걸 감지
    const signupUserId = userIdSector.value;

    if(signupUserId.trim() === ''){//아이디칸에 아무것도 작성하지 않았을 경우
        idmessageDivSector.textContent = "아이디는 필수 입력입니다.";
        idmessageDivSector.style.color = "red";
        return;
    }

    try{//아이디를 입력했을때 중복을 확인한다.
        const response = await fetch('/api/checkLoginId', {
            method: 'POST',
            headers:{
                'Content-Type':'application/json',
            },
            body: JSON.stringify({signupUserId: signupUserId}),
        });
        const responseresult = await response.json();
        if(responseresult.isDuplicate){//읽어온 값이 중복일 경우에
            idmessageDivSector.textContent = "사용중인 아이디입니다 다른아이디를 입력해주세요.";
            idmessageDivSector.style.color = "red";
        }
        else {
            idmessageDivSector.textContent = "";
        }
    }catch (error){
        console.error('Error:', error);
    }
})