grammar Calculette;


@parser::members {

    private TablesSymboles tablesSymboles = new TablesSymboles();

    private int _cur_label = 1;
    /** générateur de nom d'étiquettes pour les boucles */
    private String newLabel() { return "Label"+(_cur_label++); }; 


    private String evalexpr ( String op, String typeExpr) {
        String res="";
        if(typeExpr.equals("double")){
            res+="F";
        }
        if ( op.equals("*") ){
            res+="MUL\n";
        } else if ( op.equals("+") ){
            res+="ADD\n";
        }else if ( op.equals("-") ){
            res+="SUB\n";
        } else if ( op.equals("/") ){
            res+="DIV\n";
        }else if ( op.equals("%") ){
            res+="MOD\n";
        }else {
           System.err.println("Opérateur arithmétique incorrect : '"+op+"'");
           throw new IllegalArgumentException("Opérateur arithmétique incorrect : '"+op+"'");
        }

        return res;
    }


    private String evalCond (String op, String typeCond){
        String res="";
        if(typeCond.equals("double")){
            res+="F";
        }

        switch(op){
            case "==":
                res+="EQUAL\n";
                break;
            case "!=":
                res+="NEQ\n";
                break;
            case "<":
                res+="INF\n";
                break;
            case ">":
                res+="SUP\n";
                break;
            case "<=":
                res+="INFEQ\n";
                break;
            case ">=":
                res+="SUPEQ\n";
                break;
            case "<>":
                res+="NEQ\n";
                break;
            default:
                System.err.println("Opérateur relationnel incorrect : '"+op+"'");
                throw new IllegalArgumentException("Opérateur relationnel incorrect : '"+op+"'");

        }
        return res;
    }


    
 
}

start : calcul  EOF ;

calcul returns [ String code ]
@init{ $code = new String(); }   // On initialise $code, pour ensuite l'utiliser comme accumulateur
@after{ System.out.println($code); }
    :   (decl { $code += $decl.code; })*
        { $code += "  JUMP Start\n"; }
        NEWLINE*

        (fonction { $code += $fonction.code; } NEWLINE* )*
        NEWLINE*

        { $code += "LABEL Start\n"; }
        (instruction { $code += $instruction.code; })*

        { $code += "  HALT\n"; }
    ;


instruction returns [ String code ] 
    : expression finInstruction 
        { 
            $code = $expression.code;
        }
    | assignation finInstruction
        { 
            $code = $assignation.code;
        }
    | output finInstruction
        {
            $code = $output.code;
        }
    | input finInstruction
        {
            $code = $input.code;
        }
    | whileLoop
        {
            $code = $whileLoop.code;
        }
    | ifCondition
        {
            $code = $ifCondition.code;
        }
    | forLoop
        {
            $code = $forLoop.code;
        }
    | bloc
        {
            $code = $bloc.code;
        }
    | RETURN expression finInstruction    
        {
            $code = $expression.code;
            VariableInfo vi = tablesSymboles.getReturn();
            if(vi.type.equals("double")){
                int adr = vi.address +1;
                $code += "STOREL "+adr+"\n";
            }
            $code+="STOREL "+vi.address+"\nRETURN\n";
        }
    | finInstruction
        {
            $code="";
        }
    ;

expression returns [ String code, String typeExpr]
@init{ $typeExpr = ""; }
    : '(' TYPE ')' expression
        {
            $code = $expression.code;

            if($TYPE.text.equals("int") && $expression.typeExpr.equals("double")){
                $code += "FTOI\n";
            }else if($TYPE.text.equals("double") && $expression.typeExpr.equals("int")){
                $code+="ITOF\n";
            }else if( ! $TYPE.text.equals($expression.typeExpr)){
                System.err.println("ERROR cast type : [" + $TYPE.text + "," + $expression.typeExpr + "], expected : 'int','double'");
            }
        }
    | op= ('+'|'-') a=expression {$typeExpr = $a.typeExpr; $code = $a.code + "PUSHI "+$op.text+"1\n"+ evalexpr("*",$typeExpr)  ;}
    | '(' a=expression ')' {$typeExpr = $a.typeExpr; $code = $a.code;}
    | a=expression op=('/'|'*'|'%') b=expression 
        {
            $typeExpr = ""; 
            if($a.typeExpr.equals("int") && $b.typeExpr.equals("int")){
                $typeExpr="int";
                $code = $a.code + $b.code + evalexpr($op.text, $typeExpr) ; 
            }else if($a.typeExpr.equals("double") && $b.typeExpr.equals("double")){
                $typeExpr="double";
                $code = $a.code + $b.code + evalexpr($op.text, $typeExpr) ; 
            }else if($a.typeExpr.equals("int") ){
                $typeExpr = "double";
                $code = $a.code + "ITOF\n" + $b.code + evalexpr($op.text, $typeExpr) ; 
            }else if($b.typeExpr.equals("int") ){
                $typeExpr = "double";
                $code = $a.code + $b.code + "ITOF\n" + evalexpr($op.text, $typeExpr) ; 
            }else{
                System.err.println("ERROR cast type : [" + $a.typeExpr + "," + $b.typeExpr + "], expected : 'int','double'");
            }

        
        }
    | a=expression op=('-'|'+') b=expression  
        {
            $typeExpr = ""; 
            if($a.typeExpr.equals("int") && $b.typeExpr.equals("int")){
                $typeExpr="int";
                $code = $a.code + $b.code + evalexpr($op.text, $typeExpr) ; 
            }else if($a.typeExpr.equals("double") && $b.typeExpr.equals("double")){
                $typeExpr="double";
                $code = $a.code + $b.code + evalexpr($op.text, $typeExpr) ; 
            }else if($a.typeExpr.equals("int") ){
                $typeExpr = "double";
                $code = $a.code + "ITOF\n" + $b.code + evalexpr($op.text, $typeExpr) ; 
            }else if($b.typeExpr.equals("int") ){
                $typeExpr = "double";
                $code = $a.code + $b.code + "ITOF\n" + evalexpr($op.text, $typeExpr) ; 
            }else{
                System.err.println("ERROR cast type : [" + $a.typeExpr + "," + $b.typeExpr + "], expected : 'int','double'");
            }
            
        
        }
    | ENTIER {$typeExpr = "int"; $code = "PUSHI "+ $ENTIER.text+"\n";}
    | FLOAT {$typeExpr = "double"; $code = "PUSHF "+ $FLOAT.text+"\n"; }
    | IDENTIFIANT {   // parametre ou par exemple output(x) 
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            $typeExpr = vi.type;
            if(vi.scope == VariableInfo.Scope.GLOBAL){
                $code = "PUSHG "+vi.address+"\n";
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "PUSHG "+adr+"\n";
                }
            }else{
                $code = "PUSHL "+vi.address+"\n";
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "PUSHL "+adr+"\n";
                }
            }

            
        }
    | IDENTIFIANT '('')' // appel de fonction
        {
            String typeFunc = tablesSymboles.getFunction($IDENTIFIANT.text);
            $typeExpr= typeFunc;
            if(typeFunc.equals("double")){
                $code = "PUSHF 0.0\n";
            }else{
                $code = "PUSHI 0\n";
            }
            $code += "CALL " + $IDENTIFIANT.text + "\n";
            
        }
    | IDENTIFIANT '(' args ')' // Appel de fonction
        {
            String typeFunc = tablesSymboles.getFunction($IDENTIFIANT.text);
            $typeExpr= typeFunc;
            if(typeFunc.equals("double")){
                $code = "PUSHF 0.0\n";
            }else{
                $code = "PUSHI 0\n";
            }
            $code += $args.code;
            $code += "CALL " + $IDENTIFIANT.text + "\n";

            for(int i=0; i < $args.size ; i++){
                $code += "POP\n";
            }
        }
    ;


decl returns [ String code ]
    :
        TYPE IDENTIFIANT finInstruction
        {

            if($TYPE.text.equals("double")){
                $code = "PUSHF 0.0\n";
            }else{
                $code = "PUSHI 0\n";
            }
            tablesSymboles.addVarDecl($IDENTIFIANT.text,$TYPE.text);

        }
        | TYPE IDENTIFIANT '=' expression finInstruction
        {
            if($TYPE.text.equals("double")){
                $code = "PUSHF 0.0\n";
            }else{
                $code = "PUSHI 0\n";
            }
            tablesSymboles.addVarDecl($IDENTIFIANT.text,$TYPE.text);

            $code += $expression.code;
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);

            if(vi.scope == VariableInfo.Scope.GLOBAL){
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREG "+adr+"\n";
                }
                $code += "STOREG "+vi.address+"\n";
            }else{
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREL "+adr+"\n";
                }
                $code += "STOREL "+vi.address+"\n";
            }
            
        }
    ;

assignation returns [ String code ] 
    : IDENTIFIANT '=' expression 
        {  
            $code = $expression.code;
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            if(vi.scope == VariableInfo.Scope.GLOBAL){
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREG "+adr+"\n";
                }
                $code += "STOREG "+vi.address+"\n";
            }else{
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREL "+adr+"\n";
                }
                $code += "STOREL "+vi.address+"\n";
            }
        }
    | IDENTIFIANT '+=' expression 
        {
            VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
            if(vi.scope == VariableInfo.Scope.GLOBAL){
                $code = "PUSHG "+vi.address+"\n";
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "PUSHG "+adr+"\n";
                }
            }else{
                $code = "PUSHL "+vi.address+"\n";
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "PUSHL "+adr+"\n";
                }
            }
            
            $code += $expression.code + "ADD\n";


            if(vi.scope == VariableInfo.Scope.GLOBAL){
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREG "+adr+"\n";
                }
                $code += "STOREG "+vi.address+"\n";
            }else{
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREL "+adr+"\n";
                }
                $code += "STOREL "+vi.address+"\n";
            }
        
        }
    ;

output returns [ String code ]
    : 
     'output' '(' expression ')'
     {
        $code = $expression.code;
        if($expression.typeExpr.equals("double")){
            $code+= "WRITEF\nPOP\n";
        }else{
            $code+= "WRITE\nPOP\n";
        }
     }

    ;

input returns [ String code ]
    : 
        'input' '(' IDENTIFIANT ')'
     {
        VariableInfo vi = tablesSymboles.getVar($IDENTIFIANT.text);
        if(vi.type.equals("double")){
            $code = "READF\n";
        }else{
            $code = "READ\n";
        }
        
        if(vi.scope == VariableInfo.Scope.GLOBAL){
            if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREG "+adr+"\n";
                }
                $code += "STOREG "+vi.address+"\n";
            }else{
                if(vi.type.equals("double")){
                    int adr = vi.address +1;
                    $code += "STOREL "+adr+"\n";
                }
                $code += "STOREL "+vi.address+"\n";
            }
     }

    ;

bloc returns [ String code ]  
    @init{ $code = new String(); } 
    
    : '{' 
            NEWLINE*
           (decl { $code += $decl.code; })*    

            NEWLINE*

            (instruction { $code += $instruction.code; })*
      '}'  
      NEWLINE*
    ;

whileLoop returns [ String code ]

    : 'while' '(' condition ')' instruction 
        {
            String debutWhile= newLabel();
            String finWhile = newLabel();
            
            $code = "LABEL "+debutWhile+"\n"
                    + $condition.code
                    + "JUMPF "+ finWhile + "\n"
                    + $instruction.code
                    + "JUMP "+ debutWhile + "\n"
                    + "LABEL " + finWhile+"\n";
        }
    
    ;

forLoop returns [ String code ]
    : 'for' '(' a=assignation ';' condition ';' b=assignation ')' instruction
        {
            String debutFor= newLabel();
            String finFor= newLabel();

            $code = $a.code
                    + "LABEL " + debutFor +"\n"
                    + $condition.code
                    + "JUMPF "+ finFor + "\n"
                    + $instruction.code
                    + $b.code
                    + "JUMP "+ debutFor +"\n"
                    + "LABEL " + finFor +"\n";
        }

    ;

ifCondition returns [ String code ] 
    : 'if' '(' condition ')' 'then' a=instruction 'else' b=instruction
        {
            String debutIf= newLabel();
            String debutElse = newLabel();
            String finElse = newLabel();

            $code = "LABEL "+debutIf+"\n"
                    + $condition.code
                    + "JUMPF "+ debutElse + "\n"
                    + $a.code
                    + "JUMP "+ finElse + "\n"
                    + "LABEL " + debutElse+"\n"
                    +$b.code+"\n"
                    + "LABEL " + finElse+"\n";

        }
    | 'if' '(' condition ')' 'then' instruction 
        {

            String debutIf= newLabel();
            String finIf = newLabel();
            
            $code = "LABEL "+debutIf+"\n"
                    + $condition.code
                    + "JUMPF "+ finIf + "\n"
                    + $instruction.code
                    + "LABEL " + finIf+"\n";
        }
    ;


condition returns [String code]
    : 
    | a0=expression op=COND b0=expression 
        {
            
            if($a0.typeExpr.equals("int") && $b0.typeExpr.equals("int")){
                $code = $a0.code + $b0.code + evalCond($op.text, "int");
                 
            }else if($a0.typeExpr.equals("double") && $b0.typeExpr.equals("double")){
                $code = $a0.code + $b0.code + evalCond($op.text, "double");

            }else if($a0.typeExpr.equals("int") ){
                $code = $a0.code + "ITOF\n" + $b0.code + evalCond($op.text, "double");

            }else if($b0.typeExpr.equals("int") ){
                $code = $a0.code + $b0.code + "ITOF\n" + evalCond($op.text, "double");

            }else{
                System.err.println("ERROR cast type : [" + $a0.typeExpr + "," + $b0.typeExpr + "], expected : 'int','double'");
            }

        
        } 
    | NOT a=condition {$code = "PUSHI 1\n" +$a.code +"SUB\n";}
    | a=condition AND b=condition {$code = $a.code + $b.code + "MUL\n";}  
    | a=condition OR b=condition {$code = $a.code + $b.code + "ADD\n";} 
    | 'True'  { $code = "  PUSHI 1\n"; }
    | 'False' { $code = "  PUSHI 0\n"; }
    ;

fonction returns [ String code ]
@init{ tablesSymboles.enterFunction() ;}  
@after{ tablesSymboles.exitFunction(); }
    : TYPE IDENTIFIANT
        {
            tablesSymboles.addFunction($IDENTIFIANT.text,$TYPE.text );
        }
        '('  params ? ')' instruction
        {
            
            $code = "LABEL "+$IDENTIFIANT.text+"\n"
                    + $instruction.code
                    + "RETURN\n";  //  Return "de sécurité"
        }
    
    ;

params
    : TYPE IDENTIFIANT
        {
            tablesSymboles.addParam($IDENTIFIANT.text,$TYPE.text);
        }
        ( ',' TYPE IDENTIFIANT
            {
                tablesSymboles.addParam($IDENTIFIANT.text,$TYPE.text);
            }
        )*
    ;
// init nécessaire à cause du ? final et donc args peut être vide (mais $args sera non null) 
args returns [ String code, int size] 
@init{ $code = new String(); $size = 0; }
    : ( expression 
    {
        $code += $expression.code;
        $size += 1;
        if($expression.typeExpr.equals("double")){
            $size += 1; //on ajoute +1 car double est de taille 2 donc 2 pop
        }
    }
    ( ',' expression
    {
        $code += $expression.code;
        $size += 1;
        if($expression.typeExpr.equals("double")){
            $size += 1; //on ajoute +1 car double est de taille 2 donc 2 pop
        }
    }
    )*
      )?
    ;

// lexer

TYPE : 'int' | 'double' ;

finInstruction : ( NEWLINE | ';' )+ ;

ENTIER : ('0'..'9')+  ;

FLOAT
    :   ('0'..'9')+ '.' ('0'..'9')* EXPONENT?
    |   '.' ('0'..'9')+ EXPONENT?
    |   ('0'..'9')+ EXPONENT
    ;

fragment
EXPONENT : ('e'|'E') ('+'|'-')? ('0'..'9')+ ;

COND : '==' | '!=' | '<' | '>' | '<=' | '>=' | '<>';

AND : 'and';
OR : 'or';
NOT : 'not';

NEWLINE : '\r'? '\n' ;

RETURN: 'return';

WS : (' '| '\t')+ -> skip; 

COMMENTAIRE  :   (('//') ~('\n')* | ('/*') .*? ('*/')) -> skip;

IDENTIFIANT : ('a'..'z' | 'A'..'Z' | '_')('a'..'z' | 'A'..'Z' | '_' | '0'..'9')*;



