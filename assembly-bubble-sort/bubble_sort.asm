.MODEL SMALL
.STACK 100H

.DATA
    ; Test Case 1: Already Sorted Array
    ;array DW 1, 2, 3, 4, 5, 6, 7, 8, 9, 10

    ;Test Case 2: Reverse-Sorted Array
    ;array DW 10, 9, 8, 7, 6, 5, 4, 3, 2, 1

    ;Test Case 3: Random Array
    array DW 89, 45, 12, 2, 73, 99, 19, 33, 5, 1  

    ;Test Case 4: Array with Duplicate Values
    ;array DW 7, 3, 9, 3, 7, 1, 5, 9, 5, 1

    ;Test Case 5: Single Pass Needed (Nearly Sorted)
    ;array DW 2, 1, 3, 4, 5, 6, 7, 8, 9, 10  
    swap_count DW 0        
    swap_flag DW 0        
    
    msg_unsorted DB 'Unsorted Array: $'
    msg_sorted DB 13, 10, 'Sorted Array: $'
    msg_swaps DB 13, 10, 'Total Swaps: $'

.CODE
MAIN PROC
    MOV AX, @DATA
    MOV DS, AX

    LEA DX, msg_unsorted
    MOV AH, 09H
    INT 21H
    CALL DISPLAY_ARRAY    

    MOV CX, 9              

OUTER_LOOP:
    MOV swap_flag, 0      
    PUSH CX                
    
    MOV CX, 9              
    MOV BX, 0              

INNER_LOOP:
    MOV AX, array[BX]      
    CMP AX, array[BX+2]    
    JBE NO_SWAP            

    XCHG AX, array[BX+2]  
    MOV array[BX], AX      
    
    INC swap_count        
    MOV swap_flag, 1      

NO_SWAP:
    ADD BX, 2              
    LOOP INNER_LOOP        

    POP CX                

    CMP swap_flag, 0      
    JE SORTING_DONE        

    LOOP OUTER_LOOP        

SORTING_DONE:
    LEA DX, msg_sorted
    MOV AH, 09H
    INT 21H
    CALL DISPLAY_ARRAY    

    LEA DX, msg_swaps
    MOV AH, 09H
    INT 21H
    MOV AX, swap_count    
    CALL PRINT_NUM        

    MOV AH, 4CH
    INT 21H
MAIN ENDP

DISPLAY_ARRAY PROC
    PUSH AX
    PUSH BX
    PUSH CX
    PUSH DX

    MOV CX, 10            
    MOV BX, 0              
PRINT_LOOP:
    MOV AX, array[BX]
    CALL PRINT_NUM        

    MOV AH, 02H
    MOV DL, ' '
    INT 21H

    ADD BX, 2              
    LOOP PRINT_LOOP

    POP DX
    POP CX
    POP BX
    POP AX
    RET
DISPLAY_ARRAY ENDP

PRINT_NUM PROC
    PUSH AX
    PUSH BX
    PUSH CX
    PUSH DX

    MOV CX, 0              
    MOV BX, 10            

DIV_LOOP:
    MOV DX, 0              
    DIV BX                
    PUSH DX                
    INC CX                
    CMP AX, 0              
    JNE DIV_LOOP          

PRINT_DIGITS:
    POP DX                
    ADD DL, 30H            
    MOV AH, 02H            
    INT 21H
    LOOP PRINT_DIGITS      

    POP DX
    POP CX
    POP BX
    POP AX
    RET
PRINT_NUM ENDP

END MAIN