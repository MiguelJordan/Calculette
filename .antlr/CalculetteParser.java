// Generated from d:/code/Calculette_antlr-master/Calculette.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class CalculetteParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, TYPE=23, ENTIER=24, 
		FLOAT=25, COND=26, AND=27, OR=28, NOT=29, NEWLINE=30, RETURN=31, WS=32, 
		COMMENTAIRE=33, IDENTIFIANT=34;
	public static final int
		RULE_start = 0, RULE_calcul = 1, RULE_instruction = 2, RULE_expression = 3, 
		RULE_decl = 4, RULE_assignation = 5, RULE_output = 6, RULE_input = 7, 
		RULE_bloc = 8, RULE_whileLoop = 9, RULE_forLoop = 10, RULE_ifCondition = 11, 
		RULE_condition = 12, RULE_fonction = 13, RULE_params = 14, RULE_args = 15, 
		RULE_finInstruction = 16;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "calcul", "instruction", "expression", "decl", "assignation", 
			"output", "input", "bloc", "whileLoop", "forLoop", "ifCondition", "condition", 
			"fonction", "params", "args", "finInstruction"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", "'+'", "'-'", "'/'", "'*'", "'%'", "'='", "'+='", 
			"'output'", "'input'", "'{'", "'}'", "'while'", "'for'", "';'", "'if'", 
			"'then'", "'else'", "'True'", "'False'", "','", null, null, null, null, 
			"'and'", "'or'", "'not'", null, "'return'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, "TYPE", 
			"ENTIER", "FLOAT", "COND", "AND", "OR", "NOT", "NEWLINE", "RETURN", "WS", 
			"COMMENTAIRE", "IDENTIFIANT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Calculette.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }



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


	    
	 

	public CalculetteParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public CalculContext calcul() {
			return getRuleContext(CalculContext.class,0);
		}
		public TerminalNode EOF() { return getToken(CalculetteParser.EOF, 0); }
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitStart(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			calcul();
			setState(35);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CalculContext extends ParserRuleContext {
		public String code;
		public DeclContext decl;
		public FonctionContext fonction;
		public InstructionContext instruction;
		public List<DeclContext> decl() {
			return getRuleContexts(DeclContext.class);
		}
		public DeclContext decl(int i) {
			return getRuleContext(DeclContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public List<FonctionContext> fonction() {
			return getRuleContexts(FonctionContext.class);
		}
		public FonctionContext fonction(int i) {
			return getRuleContext(FonctionContext.class,i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public CalculContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_calcul; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterCalcul(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitCalcul(this);
		}
	}

	public final CalculContext calcul() throws RecognitionException {
		CalculContext _localctx = new CalculContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_calcul);
		 ((CalculContext)_localctx).code =  new String(); 
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(42);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(37);
					((CalculContext)_localctx).decl = decl();
					 _localctx.code += ((CalculContext)_localctx).decl.code; 
					}
					} 
				}
				setState(44);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			 _localctx.code += "  JUMP Start\n"; 
			setState(49);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(46);
					match(NEWLINE);
					}
					} 
				}
				setState(51);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(62);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TYPE) {
				{
				{
				setState(52);
				((CalculContext)_localctx).fonction = fonction();
				 _localctx.code += ((CalculContext)_localctx).fonction.code; 
				setState(57);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(54);
						match(NEWLINE);
						}
						} 
					}
					setState(59);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				}
				}
				}
				setState(64);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(68);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(65);
					match(NEWLINE);
					}
					} 
				}
				setState(70);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			}
			 _localctx.code += "LABEL Start\n"; 
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 20451679258L) != 0)) {
				{
				{
				setState(72);
				((CalculContext)_localctx).instruction = instruction();
				 _localctx.code += ((CalculContext)_localctx).instruction.code; 
				}
				}
				setState(79);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			 _localctx.code += "  HALT\n"; 
			}
			_ctx.stop = _input.LT(-1);
			 System.out.println(_localctx.code); 
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstructionContext extends ParserRuleContext {
		public String code;
		public ExpressionContext expression;
		public AssignationContext assignation;
		public OutputContext output;
		public InputContext input;
		public WhileLoopContext whileLoop;
		public IfConditionContext ifCondition;
		public ForLoopContext forLoop;
		public BlocContext bloc;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public FinInstructionContext finInstruction() {
			return getRuleContext(FinInstructionContext.class,0);
		}
		public AssignationContext assignation() {
			return getRuleContext(AssignationContext.class,0);
		}
		public OutputContext output() {
			return getRuleContext(OutputContext.class,0);
		}
		public InputContext input() {
			return getRuleContext(InputContext.class,0);
		}
		public WhileLoopContext whileLoop() {
			return getRuleContext(WhileLoopContext.class,0);
		}
		public IfConditionContext ifCondition() {
			return getRuleContext(IfConditionContext.class,0);
		}
		public ForLoopContext forLoop() {
			return getRuleContext(ForLoopContext.class,0);
		}
		public BlocContext bloc() {
			return getRuleContext(BlocContext.class,0);
		}
		public TerminalNode RETURN() { return getToken(CalculetteParser.RETURN, 0); }
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitInstruction(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_instruction);
		try {
			setState(118);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(82);
				((InstructionContext)_localctx).expression = expression(0);
				setState(83);
				finInstruction();
				 
				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).expression.code;
				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(86);
				((InstructionContext)_localctx).assignation = assignation();
				setState(87);
				finInstruction();
				 
				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).assignation.code;
				        
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(90);
				((InstructionContext)_localctx).output = output();
				setState(91);
				finInstruction();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).output.code;
				        
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(94);
				((InstructionContext)_localctx).input = input();
				setState(95);
				finInstruction();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).input.code;
				        
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(98);
				((InstructionContext)_localctx).whileLoop = whileLoop();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).whileLoop.code;
				        
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(101);
				((InstructionContext)_localctx).ifCondition = ifCondition();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).ifCondition.code;
				        
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(104);
				((InstructionContext)_localctx).forLoop = forLoop();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).forLoop.code;
				        
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(107);
				((InstructionContext)_localctx).bloc = bloc();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).bloc.code;
				        
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(110);
				match(RETURN);
				setState(111);
				((InstructionContext)_localctx).expression = expression(0);
				setState(112);
				finInstruction();

				            ((InstructionContext)_localctx).code =  ((InstructionContext)_localctx).expression.code;
				            VariableInfo vi = tablesSymboles.getReturn();
				            if(vi.type.equals("double")){
				                int adr = vi.address +1;
				                _localctx.code += "STOREL "+adr+"\n";
				            }
				            _localctx.code+="STOREL "+vi.address+"\nRETURN\n";
				        
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(115);
				finInstruction();

				            ((InstructionContext)_localctx).code = "";
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public String code;
		public String typeExpr;
		public ExpressionContext a;
		public Token TYPE;
		public ExpressionContext expression;
		public Token op;
		public Token ENTIER;
		public Token FLOAT;
		public Token IDENTIFIANT;
		public ArgsContext args;
		public ExpressionContext b;
		public TerminalNode TYPE() { return getToken(CalculetteParser.TYPE, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode ENTIER() { return getToken(CalculetteParser.ENTIER, 0); }
		public TerminalNode FLOAT() { return getToken(CalculetteParser.FLOAT, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitExpression(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 6;
		enterRecursionRule(_localctx, 6, RULE_expression, _p);
		 ((ExpressionContext)_localctx).typeExpr =  ""; 
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				{
				setState(121);
				match(T__0);
				setState(122);
				((ExpressionContext)_localctx).TYPE = match(TYPE);
				setState(123);
				match(T__1);
				setState(124);
				((ExpressionContext)_localctx).expression = expression(10);

				            ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).expression.code;

				            if((((ExpressionContext)_localctx).TYPE!=null?((ExpressionContext)_localctx).TYPE.getText():null).equals("int") && ((ExpressionContext)_localctx).expression.typeExpr.equals("double")){
				                _localctx.code += "FTOI\n";
				            }else if((((ExpressionContext)_localctx).TYPE!=null?((ExpressionContext)_localctx).TYPE.getText():null).equals("double") && ((ExpressionContext)_localctx).expression.typeExpr.equals("int")){
				                _localctx.code+="ITOF\n";
				            }else if( ! (((ExpressionContext)_localctx).TYPE!=null?((ExpressionContext)_localctx).TYPE.getText():null).equals(((ExpressionContext)_localctx).expression.typeExpr)){
				                System.err.println("ERROR cast type : [" + (((ExpressionContext)_localctx).TYPE!=null?((ExpressionContext)_localctx).TYPE.getText():null) + "," + ((ExpressionContext)_localctx).expression.typeExpr + "], expected : 'int','double'");
				            }
				        
				}
				break;
			case 2:
				{
				setState(127);
				((ExpressionContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==T__2 || _la==T__3) ) {
					((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(128);
				((ExpressionContext)_localctx).a = ((ExpressionContext)_localctx).expression = expression(9);
				((ExpressionContext)_localctx).typeExpr =  ((ExpressionContext)_localctx).a.typeExpr; ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + "PUSHI "+(((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)+"1\n"+ evalexpr("*",_localctx.typeExpr)  ;
				}
				break;
			case 3:
				{
				setState(131);
				match(T__0);
				setState(132);
				((ExpressionContext)_localctx).a = ((ExpressionContext)_localctx).expression = expression(0);
				setState(133);
				match(T__1);
				((ExpressionContext)_localctx).typeExpr =  ((ExpressionContext)_localctx).a.typeExpr; ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code;
				}
				break;
			case 4:
				{
				setState(136);
				((ExpressionContext)_localctx).ENTIER = match(ENTIER);
				((ExpressionContext)_localctx).typeExpr =  "int"; ((ExpressionContext)_localctx).code =  "PUSHI "+ (((ExpressionContext)_localctx).ENTIER!=null?((ExpressionContext)_localctx).ENTIER.getText():null)+"\n";
				}
				break;
			case 5:
				{
				setState(138);
				((ExpressionContext)_localctx).FLOAT = match(FLOAT);
				((ExpressionContext)_localctx).typeExpr =  "double"; ((ExpressionContext)_localctx).code =  "PUSHF "+ (((ExpressionContext)_localctx).FLOAT!=null?((ExpressionContext)_localctx).FLOAT.getText():null)+"\n"; 
				}
				break;
			case 6:
				{
				setState(140);
				((ExpressionContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				   // parametre ou par exemple output(x) 
				            VariableInfo vi = tablesSymboles.getVar((((ExpressionContext)_localctx).IDENTIFIANT!=null?((ExpressionContext)_localctx).IDENTIFIANT.getText():null));
				            ((ExpressionContext)_localctx).typeExpr =  vi.type;
				            if(vi.scope == VariableInfo.Scope.GLOBAL){
				                ((ExpressionContext)_localctx).code =  "PUSHG "+vi.address+"\n";
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "PUSHG "+adr+"\n";
				                }
				            }else{
				                ((ExpressionContext)_localctx).code =  "PUSHL "+vi.address+"\n";
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "PUSHL "+adr+"\n";
				                }
				            }

				            
				        
				}
				break;
			case 7:
				{
				setState(142);
				((ExpressionContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(143);
				match(T__0);
				setState(144);
				match(T__1);

				            String typeFunc = tablesSymboles.getFunction((((ExpressionContext)_localctx).IDENTIFIANT!=null?((ExpressionContext)_localctx).IDENTIFIANT.getText():null));
				            ((ExpressionContext)_localctx).typeExpr =  typeFunc;
				            if(typeFunc.equals("double")){
				                ((ExpressionContext)_localctx).code =  "PUSHF 0.0\n";
				            }else{
				                ((ExpressionContext)_localctx).code =  "PUSHI 0\n";
				            }
				            _localctx.code += "CALL " + (((ExpressionContext)_localctx).IDENTIFIANT!=null?((ExpressionContext)_localctx).IDENTIFIANT.getText():null) + "\n";
				            
				        
				}
				break;
			case 8:
				{
				setState(146);
				((ExpressionContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(147);
				match(T__0);
				setState(148);
				((ExpressionContext)_localctx).args = args();
				setState(149);
				match(T__1);

				            String typeFunc = tablesSymboles.getFunction((((ExpressionContext)_localctx).IDENTIFIANT!=null?((ExpressionContext)_localctx).IDENTIFIANT.getText():null));
				            ((ExpressionContext)_localctx).typeExpr =  typeFunc;
				            if(typeFunc.equals("double")){
				                ((ExpressionContext)_localctx).code =  "PUSHF 0.0\n";
				            }else{
				                ((ExpressionContext)_localctx).code =  "PUSHI 0\n";
				            }
				            _localctx.code += ((ExpressionContext)_localctx).args.code;
				            _localctx.code += "CALL " + (((ExpressionContext)_localctx).IDENTIFIANT!=null?((ExpressionContext)_localctx).IDENTIFIANT.getText():null) + "\n";

				            for(int i=0; i < ((ExpressionContext)_localctx).args.size ; i++){
				                _localctx.code += "POP\n";
				            }
				        
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(166);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(164);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(154);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(155);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 224L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(156);
						((ExpressionContext)_localctx).b = ((ExpressionContext)_localctx).expression = expression(8);

						                      ((ExpressionContext)_localctx).typeExpr =  ""; 
						                      if(((ExpressionContext)_localctx).a.typeExpr.equals("int") && ((ExpressionContext)_localctx).b.typeExpr.equals("int")){
						                          ((ExpressionContext)_localctx).typeExpr = "int";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + ((ExpressionContext)_localctx).b.code + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else if(((ExpressionContext)_localctx).a.typeExpr.equals("double") && ((ExpressionContext)_localctx).b.typeExpr.equals("double")){
						                          ((ExpressionContext)_localctx).typeExpr = "double";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + ((ExpressionContext)_localctx).b.code + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else if(((ExpressionContext)_localctx).a.typeExpr.equals("int") ){
						                          ((ExpressionContext)_localctx).typeExpr =  "double";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + "ITOF\n" + ((ExpressionContext)_localctx).b.code + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else if(((ExpressionContext)_localctx).b.typeExpr.equals("int") ){
						                          ((ExpressionContext)_localctx).typeExpr =  "double";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + ((ExpressionContext)_localctx).b.code + "ITOF\n" + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else{
						                          System.err.println("ERROR cast type : [" + ((ExpressionContext)_localctx).a.typeExpr + "," + ((ExpressionContext)_localctx).b.typeExpr + "], expected : 'int','double'");
						                      }

						                  
						                  
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(159);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(160);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__2 || _la==T__3) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(161);
						((ExpressionContext)_localctx).b = ((ExpressionContext)_localctx).expression = expression(7);

						                      ((ExpressionContext)_localctx).typeExpr =  ""; 
						                      if(((ExpressionContext)_localctx).a.typeExpr.equals("int") && ((ExpressionContext)_localctx).b.typeExpr.equals("int")){
						                          ((ExpressionContext)_localctx).typeExpr = "int";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + ((ExpressionContext)_localctx).b.code + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else if(((ExpressionContext)_localctx).a.typeExpr.equals("double") && ((ExpressionContext)_localctx).b.typeExpr.equals("double")){
						                          ((ExpressionContext)_localctx).typeExpr = "double";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + ((ExpressionContext)_localctx).b.code + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else if(((ExpressionContext)_localctx).a.typeExpr.equals("int") ){
						                          ((ExpressionContext)_localctx).typeExpr =  "double";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + "ITOF\n" + ((ExpressionContext)_localctx).b.code + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else if(((ExpressionContext)_localctx).b.typeExpr.equals("int") ){
						                          ((ExpressionContext)_localctx).typeExpr =  "double";
						                          ((ExpressionContext)_localctx).code =  ((ExpressionContext)_localctx).a.code + ((ExpressionContext)_localctx).b.code + "ITOF\n" + evalexpr((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), _localctx.typeExpr) ; 
						                      }else{
						                          System.err.println("ERROR cast type : [" + ((ExpressionContext)_localctx).a.typeExpr + "," + ((ExpressionContext)_localctx).b.typeExpr + "], expected : 'int','double'");
						                      }
						                      
						                  
						                  
						}
						break;
					}
					} 
				}
				setState(168);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclContext extends ParserRuleContext {
		public String code;
		public Token TYPE;
		public Token IDENTIFIANT;
		public ExpressionContext expression;
		public TerminalNode TYPE() { return getToken(CalculetteParser.TYPE, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public FinInstructionContext finInstruction() {
			return getRuleContext(FinInstructionContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public DeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitDecl(this);
		}
	}

	public final DeclContext decl() throws RecognitionException {
		DeclContext _localctx = new DeclContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_decl);
		try {
			setState(181);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(169);
				((DeclContext)_localctx).TYPE = match(TYPE);
				setState(170);
				((DeclContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(171);
				finInstruction();


				            if((((DeclContext)_localctx).TYPE!=null?((DeclContext)_localctx).TYPE.getText():null).equals("double")){
				                ((DeclContext)_localctx).code =  "PUSHF 0.0\n";
				            }else{
				                ((DeclContext)_localctx).code =  "PUSHI 0\n";
				            }
				            tablesSymboles.addVarDecl((((DeclContext)_localctx).IDENTIFIANT!=null?((DeclContext)_localctx).IDENTIFIANT.getText():null),(((DeclContext)_localctx).TYPE!=null?((DeclContext)_localctx).TYPE.getText():null));

				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(174);
				((DeclContext)_localctx).TYPE = match(TYPE);
				setState(175);
				((DeclContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(176);
				match(T__7);
				setState(177);
				((DeclContext)_localctx).expression = expression(0);
				setState(178);
				finInstruction();

				            if((((DeclContext)_localctx).TYPE!=null?((DeclContext)_localctx).TYPE.getText():null).equals("double")){
				                ((DeclContext)_localctx).code =  "PUSHF 0.0\n";
				            }else{
				                ((DeclContext)_localctx).code =  "PUSHI 0\n";
				            }
				            tablesSymboles.addVarDecl((((DeclContext)_localctx).IDENTIFIANT!=null?((DeclContext)_localctx).IDENTIFIANT.getText():null),(((DeclContext)_localctx).TYPE!=null?((DeclContext)_localctx).TYPE.getText():null));

				            _localctx.code += ((DeclContext)_localctx).expression.code;
				            VariableInfo vi = tablesSymboles.getVar((((DeclContext)_localctx).IDENTIFIANT!=null?((DeclContext)_localctx).IDENTIFIANT.getText():null));

				            if(vi.scope == VariableInfo.Scope.GLOBAL){
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "STOREG "+adr+"\n";
				                }
				                _localctx.code += "STOREG "+vi.address+"\n";
				            }else{
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "STOREL "+adr+"\n";
				                }
				                _localctx.code += "STOREL "+vi.address+"\n";
				            }
				            
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignationContext extends ParserRuleContext {
		public String code;
		public Token IDENTIFIANT;
		public ExpressionContext expression;
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AssignationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterAssignation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitAssignation(this);
		}
	}

	public final AssignationContext assignation() throws RecognitionException {
		AssignationContext _localctx = new AssignationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_assignation);
		try {
			setState(193);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(183);
				((AssignationContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(184);
				match(T__7);
				setState(185);
				((AssignationContext)_localctx).expression = expression(0);
				  
				            ((AssignationContext)_localctx).code =  ((AssignationContext)_localctx).expression.code;
				            VariableInfo vi = tablesSymboles.getVar((((AssignationContext)_localctx).IDENTIFIANT!=null?((AssignationContext)_localctx).IDENTIFIANT.getText():null));
				            if(vi.scope == VariableInfo.Scope.GLOBAL){
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "STOREG "+adr+"\n";
				                }
				                _localctx.code += "STOREG "+vi.address+"\n";
				            }else{
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "STOREL "+adr+"\n";
				                }
				                _localctx.code += "STOREL "+vi.address+"\n";
				            }
				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(188);
				((AssignationContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
				setState(189);
				match(T__8);
				setState(190);
				((AssignationContext)_localctx).expression = expression(0);

				            VariableInfo vi = tablesSymboles.getVar((((AssignationContext)_localctx).IDENTIFIANT!=null?((AssignationContext)_localctx).IDENTIFIANT.getText():null));
				            if(vi.scope == VariableInfo.Scope.GLOBAL){
				                ((AssignationContext)_localctx).code =  "PUSHG "+vi.address+"\n";
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "PUSHG "+adr+"\n";
				                }
				            }else{
				                ((AssignationContext)_localctx).code =  "PUSHL "+vi.address+"\n";
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "PUSHL "+adr+"\n";
				                }
				            }
				            
				            _localctx.code += ((AssignationContext)_localctx).expression.code + "ADD\n";


				            if(vi.scope == VariableInfo.Scope.GLOBAL){
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "STOREG "+adr+"\n";
				                }
				                _localctx.code += "STOREG "+vi.address+"\n";
				            }else{
				                if(vi.type.equals("double")){
				                    int adr = vi.address +1;
				                    _localctx.code += "STOREL "+adr+"\n";
				                }
				                _localctx.code += "STOREL "+vi.address+"\n";
				            }
				        
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OutputContext extends ParserRuleContext {
		public String code;
		public ExpressionContext expression;
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public OutputContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_output; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterOutput(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitOutput(this);
		}
	}

	public final OutputContext output() throws RecognitionException {
		OutputContext _localctx = new OutputContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_output);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(195);
			match(T__9);
			setState(196);
			match(T__0);
			setState(197);
			((OutputContext)_localctx).expression = expression(0);
			setState(198);
			match(T__1);

			        ((OutputContext)_localctx).code =  ((OutputContext)_localctx).expression.code;
			        if(((OutputContext)_localctx).expression.typeExpr.equals("double")){
			            _localctx.code+= "WRITEF\nPOP\n";
			        }else{
			            _localctx.code+= "WRITE\nPOP\n";
			        }
			     
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputContext extends ParserRuleContext {
		public String code;
		public Token IDENTIFIANT;
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public InputContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_input; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterInput(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitInput(this);
		}
	}

	public final InputContext input() throws RecognitionException {
		InputContext _localctx = new InputContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_input);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(201);
			match(T__10);
			setState(202);
			match(T__0);
			setState(203);
			((InputContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);
			setState(204);
			match(T__1);

			        VariableInfo vi = tablesSymboles.getVar((((InputContext)_localctx).IDENTIFIANT!=null?((InputContext)_localctx).IDENTIFIANT.getText():null));
			        if(vi.type.equals("double")){
			            ((InputContext)_localctx).code =  "READF\n";
			        }else{
			            ((InputContext)_localctx).code =  "READ\n";
			        }
			        
			        if(vi.scope == VariableInfo.Scope.GLOBAL){
			            if(vi.type.equals("double")){
			                    int adr = vi.address +1;
			                    _localctx.code += "STOREG "+adr+"\n";
			                }
			                _localctx.code += "STOREG "+vi.address+"\n";
			            }else{
			                if(vi.type.equals("double")){
			                    int adr = vi.address +1;
			                    _localctx.code += "STOREL "+adr+"\n";
			                }
			                _localctx.code += "STOREL "+vi.address+"\n";
			            }
			     
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlocContext extends ParserRuleContext {
		public String code;
		public DeclContext decl;
		public InstructionContext instruction;
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public List<DeclContext> decl() {
			return getRuleContexts(DeclContext.class);
		}
		public DeclContext decl(int i) {
			return getRuleContext(DeclContext.class,i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public BlocContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterBloc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitBloc(this);
		}
	}

	public final BlocContext bloc() throws RecognitionException {
		BlocContext _localctx = new BlocContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_bloc);
		 ((BlocContext)_localctx).code =  new String(); 
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(207);
			match(T__11);
			setState(211);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(208);
					match(NEWLINE);
					}
					} 
				}
				setState(213);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			}
			setState(219);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TYPE) {
				{
				{
				setState(214);
				((BlocContext)_localctx).decl = decl();
				 _localctx.code += ((BlocContext)_localctx).decl.code; 
				}
				}
				setState(221);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(225);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(222);
					match(NEWLINE);
					}
					} 
				}
				setState(227);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			}
			setState(233);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 20451679258L) != 0)) {
				{
				{
				setState(228);
				((BlocContext)_localctx).instruction = instruction();
				 _localctx.code += ((BlocContext)_localctx).instruction.code; 
				}
				}
				setState(235);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(236);
			match(T__12);
			setState(240);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(237);
					match(NEWLINE);
					}
					} 
				}
				setState(242);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileLoopContext extends ParserRuleContext {
		public String code;
		public ConditionContext condition;
		public InstructionContext instruction;
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public InstructionContext instruction() {
			return getRuleContext(InstructionContext.class,0);
		}
		public WhileLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterWhileLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitWhileLoop(this);
		}
	}

	public final WhileLoopContext whileLoop() throws RecognitionException {
		WhileLoopContext _localctx = new WhileLoopContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_whileLoop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			match(T__13);
			setState(244);
			match(T__0);
			setState(245);
			((WhileLoopContext)_localctx).condition = condition(0);
			setState(246);
			match(T__1);
			setState(247);
			((WhileLoopContext)_localctx).instruction = instruction();

			            String debutWhile= newLabel();
			            String finWhile = newLabel();
			            
			            ((WhileLoopContext)_localctx).code =  "LABEL "+debutWhile+"\n"
			                    + ((WhileLoopContext)_localctx).condition.code
			                    + "JUMPF "+ finWhile + "\n"
			                    + ((WhileLoopContext)_localctx).instruction.code
			                    + "JUMP "+ debutWhile + "\n"
			                    + "LABEL " + finWhile+"\n";
			        
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForLoopContext extends ParserRuleContext {
		public String code;
		public AssignationContext a;
		public ConditionContext condition;
		public AssignationContext b;
		public InstructionContext instruction;
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public InstructionContext instruction() {
			return getRuleContext(InstructionContext.class,0);
		}
		public List<AssignationContext> assignation() {
			return getRuleContexts(AssignationContext.class);
		}
		public AssignationContext assignation(int i) {
			return getRuleContext(AssignationContext.class,i);
		}
		public ForLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterForLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitForLoop(this);
		}
	}

	public final ForLoopContext forLoop() throws RecognitionException {
		ForLoopContext _localctx = new ForLoopContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_forLoop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(250);
			match(T__14);
			setState(251);
			match(T__0);
			setState(252);
			((ForLoopContext)_localctx).a = assignation();
			setState(253);
			match(T__15);
			setState(254);
			((ForLoopContext)_localctx).condition = condition(0);
			setState(255);
			match(T__15);
			setState(256);
			((ForLoopContext)_localctx).b = assignation();
			setState(257);
			match(T__1);
			setState(258);
			((ForLoopContext)_localctx).instruction = instruction();

			            String debutFor= newLabel();
			            String finFor= newLabel();

			            ((ForLoopContext)_localctx).code =  ((ForLoopContext)_localctx).a.code
			                    + "LABEL " + debutFor +"\n"
			                    + ((ForLoopContext)_localctx).condition.code
			                    + "JUMPF "+ finFor + "\n"
			                    + ((ForLoopContext)_localctx).instruction.code
			                    + ((ForLoopContext)_localctx).b.code
			                    + "JUMP "+ debutFor +"\n"
			                    + "LABEL " + finFor +"\n";
			        
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfConditionContext extends ParserRuleContext {
		public String code;
		public ConditionContext condition;
		public InstructionContext a;
		public InstructionContext b;
		public InstructionContext instruction;
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public IfConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterIfCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitIfCondition(this);
		}
	}

	public final IfConditionContext ifCondition() throws RecognitionException {
		IfConditionContext _localctx = new IfConditionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_ifCondition);
		try {
			setState(279);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(261);
				match(T__16);
				setState(262);
				match(T__0);
				setState(263);
				((IfConditionContext)_localctx).condition = condition(0);
				setState(264);
				match(T__1);
				setState(265);
				match(T__17);
				setState(266);
				((IfConditionContext)_localctx).a = instruction();
				setState(267);
				match(T__18);
				setState(268);
				((IfConditionContext)_localctx).b = instruction();

				            String debutIf= newLabel();
				            String debutElse = newLabel();
				            String finElse = newLabel();

				            ((IfConditionContext)_localctx).code =  "LABEL "+debutIf+"\n"
				                    + ((IfConditionContext)_localctx).condition.code
				                    + "JUMPF "+ debutElse + "\n"
				                    + ((IfConditionContext)_localctx).a.code
				                    + "JUMP "+ finElse + "\n"
				                    + "LABEL " + debutElse+"\n"
				                    +((IfConditionContext)_localctx).b.code+"\n"
				                    + "LABEL " + finElse+"\n";

				        
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(271);
				match(T__16);
				setState(272);
				match(T__0);
				setState(273);
				((IfConditionContext)_localctx).condition = condition(0);
				setState(274);
				match(T__1);
				setState(275);
				match(T__17);
				setState(276);
				((IfConditionContext)_localctx).instruction = instruction();


				            String debutIf= newLabel();
				            String finIf = newLabel();
				            
				            ((IfConditionContext)_localctx).code =  "LABEL "+debutIf+"\n"
				                    + ((IfConditionContext)_localctx).condition.code
				                    + "JUMPF "+ finIf + "\n"
				                    + ((IfConditionContext)_localctx).instruction.code
				                    + "LABEL " + finIf+"\n";
				        
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionContext extends ParserRuleContext {
		public String code;
		public ConditionContext a;
		public ExpressionContext a0;
		public Token op;
		public ExpressionContext b0;
		public ConditionContext b;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode COND() { return getToken(CalculetteParser.COND, 0); }
		public TerminalNode NOT() { return getToken(CalculetteParser.NOT, 0); }
		public List<ConditionContext> condition() {
			return getRuleContexts(ConditionContext.class);
		}
		public ConditionContext condition(int i) {
			return getRuleContext(ConditionContext.class,i);
		}
		public TerminalNode AND() { return getToken(CalculetteParser.AND, 0); }
		public TerminalNode OR() { return getToken(CalculetteParser.OR, 0); }
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitCondition(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		return condition(0);
	}

	private ConditionContext condition(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ConditionContext _localctx = new ConditionContext(_ctx, _parentState);
		ConditionContext _prevctx = _localctx;
		int _startState = 24;
		enterRecursionRule(_localctx, 24, RULE_condition, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(295);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				{
				}
				break;
			case 2:
				{
				setState(282);
				((ConditionContext)_localctx).a0 = expression(0);
				setState(283);
				((ConditionContext)_localctx).op = match(COND);
				setState(284);
				((ConditionContext)_localctx).b0 = expression(0);

				            
				            if(((ConditionContext)_localctx).a0.typeExpr.equals("int") && ((ConditionContext)_localctx).b0.typeExpr.equals("int")){
				                ((ConditionContext)_localctx).code =  ((ConditionContext)_localctx).a0.code + ((ConditionContext)_localctx).b0.code + evalCond((((ConditionContext)_localctx).op!=null?((ConditionContext)_localctx).op.getText():null), "int");
				                 
				            }else if(((ConditionContext)_localctx).a0.typeExpr.equals("double") && ((ConditionContext)_localctx).b0.typeExpr.equals("double")){
				                ((ConditionContext)_localctx).code =  ((ConditionContext)_localctx).a0.code + ((ConditionContext)_localctx).b0.code + evalCond((((ConditionContext)_localctx).op!=null?((ConditionContext)_localctx).op.getText():null), "double");

				            }else if(((ConditionContext)_localctx).a0.typeExpr.equals("int") ){
				                ((ConditionContext)_localctx).code =  ((ConditionContext)_localctx).a0.code + "ITOF\n" + ((ConditionContext)_localctx).b0.code + evalCond((((ConditionContext)_localctx).op!=null?((ConditionContext)_localctx).op.getText():null), "double");

				            }else if(((ConditionContext)_localctx).b0.typeExpr.equals("int") ){
				                ((ConditionContext)_localctx).code =  ((ConditionContext)_localctx).a0.code + ((ConditionContext)_localctx).b0.code + "ITOF\n" + evalCond((((ConditionContext)_localctx).op!=null?((ConditionContext)_localctx).op.getText():null), "double");

				            }else{
				                System.err.println("ERROR cast type : [" + ((ConditionContext)_localctx).a0.typeExpr + "," + ((ConditionContext)_localctx).b0.typeExpr + "], expected : 'int','double'");
				            }

				        
				        
				}
				break;
			case 3:
				{
				setState(287);
				match(NOT);
				setState(288);
				((ConditionContext)_localctx).a = condition(5);
				((ConditionContext)_localctx).code =  "PUSHI 1\n" +((ConditionContext)_localctx).a.code +"SUB\n";
				}
				break;
			case 4:
				{
				setState(291);
				match(T__19);
				 ((ConditionContext)_localctx).code =  "  PUSHI 1\n"; 
				}
				break;
			case 5:
				{
				setState(293);
				match(T__20);
				 ((ConditionContext)_localctx).code =  "  PUSHI 0\n"; 
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(309);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(307);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
					case 1:
						{
						_localctx = new ConditionContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_condition);
						setState(297);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(298);
						match(AND);
						setState(299);
						((ConditionContext)_localctx).b = condition(5);
						((ConditionContext)_localctx).code =  ((ConditionContext)_localctx).a.code + ((ConditionContext)_localctx).b.code + "MUL\n";
						}
						break;
					case 2:
						{
						_localctx = new ConditionContext(_parentctx, _parentState);
						_localctx.a = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_condition);
						setState(302);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(303);
						match(OR);
						setState(304);
						((ConditionContext)_localctx).b = condition(4);
						((ConditionContext)_localctx).code =  ((ConditionContext)_localctx).a.code + ((ConditionContext)_localctx).b.code + "ADD\n";
						}
						break;
					}
					} 
				}
				setState(311);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FonctionContext extends ParserRuleContext {
		public String code;
		public Token TYPE;
		public Token IDENTIFIANT;
		public InstructionContext instruction;
		public TerminalNode TYPE() { return getToken(CalculetteParser.TYPE, 0); }
		public TerminalNode IDENTIFIANT() { return getToken(CalculetteParser.IDENTIFIANT, 0); }
		public InstructionContext instruction() {
			return getRuleContext(InstructionContext.class,0);
		}
		public ParamsContext params() {
			return getRuleContext(ParamsContext.class,0);
		}
		public FonctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fonction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterFonction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitFonction(this);
		}
	}

	public final FonctionContext fonction() throws RecognitionException {
		FonctionContext _localctx = new FonctionContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_fonction);
		 tablesSymboles.enterFunction() ;
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(312);
			((FonctionContext)_localctx).TYPE = match(TYPE);
			setState(313);
			((FonctionContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);

			            tablesSymboles.addFunction((((FonctionContext)_localctx).IDENTIFIANT!=null?((FonctionContext)_localctx).IDENTIFIANT.getText():null),(((FonctionContext)_localctx).TYPE!=null?((FonctionContext)_localctx).TYPE.getText():null) );
			        
			setState(315);
			match(T__0);
			setState(317);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TYPE) {
				{
				setState(316);
				params();
				}
			}

			setState(319);
			match(T__1);
			setState(320);
			((FonctionContext)_localctx).instruction = instruction();

			            
			            ((FonctionContext)_localctx).code =  "LABEL "+(((FonctionContext)_localctx).IDENTIFIANT!=null?((FonctionContext)_localctx).IDENTIFIANT.getText():null)+"\n"
			                    + ((FonctionContext)_localctx).instruction.code
			                    + "RETURN\n";  //  Return "de sécurité"
			        
			}
			_ctx.stop = _input.LT(-1);
			 tablesSymboles.exitFunction(); 
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParamsContext extends ParserRuleContext {
		public Token TYPE;
		public Token IDENTIFIANT;
		public List<TerminalNode> TYPE() { return getTokens(CalculetteParser.TYPE); }
		public TerminalNode TYPE(int i) {
			return getToken(CalculetteParser.TYPE, i);
		}
		public List<TerminalNode> IDENTIFIANT() { return getTokens(CalculetteParser.IDENTIFIANT); }
		public TerminalNode IDENTIFIANT(int i) {
			return getToken(CalculetteParser.IDENTIFIANT, i);
		}
		public ParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_params; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitParams(this);
		}
	}

	public final ParamsContext params() throws RecognitionException {
		ParamsContext _localctx = new ParamsContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(323);
			((ParamsContext)_localctx).TYPE = match(TYPE);
			setState(324);
			((ParamsContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);

			            tablesSymboles.addParam((((ParamsContext)_localctx).IDENTIFIANT!=null?((ParamsContext)_localctx).IDENTIFIANT.getText():null),(((ParamsContext)_localctx).TYPE!=null?((ParamsContext)_localctx).TYPE.getText():null));
			        
			setState(332);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__21) {
				{
				{
				setState(326);
				match(T__21);
				setState(327);
				((ParamsContext)_localctx).TYPE = match(TYPE);
				setState(328);
				((ParamsContext)_localctx).IDENTIFIANT = match(IDENTIFIANT);

				                tablesSymboles.addParam((((ParamsContext)_localctx).IDENTIFIANT!=null?((ParamsContext)_localctx).IDENTIFIANT.getText():null),(((ParamsContext)_localctx).TYPE!=null?((ParamsContext)_localctx).TYPE.getText():null));
				            
				}
				}
				setState(334);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgsContext extends ParserRuleContext {
		public String code;
		public int size;
		public ExpressionContext expression;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ArgsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_args; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterArgs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitArgs(this);
		}
	}

	public final ArgsContext args() throws RecognitionException {
		ArgsContext _localctx = new ArgsContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_args);
		 ((ArgsContext)_localctx).code =  new String(); ((ArgsContext)_localctx).size =  0; 
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(346);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 17230200858L) != 0)) {
				{
				setState(335);
				((ArgsContext)_localctx).expression = expression(0);

				        _localctx.code += ((ArgsContext)_localctx).expression.code;
				        _localctx.size += 1;
				        if(((ArgsContext)_localctx).expression.typeExpr.equals("double")){
				            _localctx.size += 1; //on ajoute +1 car double est de taille 2 donc 2 pop
				        }
				    
				setState(343);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__21) {
					{
					{
					setState(337);
					match(T__21);
					setState(338);
					((ArgsContext)_localctx).expression = expression(0);

					        _localctx.code += ((ArgsContext)_localctx).expression.code;
					        _localctx.size += 1;
					        if(((ArgsContext)_localctx).expression.typeExpr.equals("double")){
					            _localctx.size += 1; //on ajoute +1 car double est de taille 2 donc 2 pop
					        }
					    
					}
					}
					setState(345);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FinInstructionContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(CalculetteParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(CalculetteParser.NEWLINE, i);
		}
		public FinInstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finInstruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).enterFinInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CalculetteListener ) ((CalculetteListener)listener).exitFinInstruction(this);
		}
	}

	public final FinInstructionContext finInstruction() throws RecognitionException {
		FinInstructionContext _localctx = new FinInstructionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_finInstruction);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(349); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(348);
					_la = _input.LA(1);
					if ( !(_la==T__15 || _la==NEWLINE) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(351); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 3:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		case 12:
			return condition_sempred((ConditionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 7);
		case 1:
			return precpred(_ctx, 6);
		}
		return true;
	}
	private boolean condition_sempred(ConditionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 2:
			return precpred(_ctx, 4);
		case 3:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\"\u0162\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0005\u0001)\b\u0001\n\u0001\f\u0001,\t\u0001"+
		"\u0001\u0001\u0001\u0001\u0005\u00010\b\u0001\n\u0001\f\u00013\t\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u00018\b\u0001\n\u0001\f\u0001"+
		";\t\u0001\u0005\u0001=\b\u0001\n\u0001\f\u0001@\t\u0001\u0001\u0001\u0005"+
		"\u0001C\b\u0001\n\u0001\f\u0001F\t\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0005\u0001L\b\u0001\n\u0001\f\u0001O\t\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0003\u0002w\b\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003"+
		"\u0003\u0099\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003\u00a5\b\u0003\n\u0003\f\u0003\u00a8\t\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00b6\b\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00c2\b\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0005\b\u00d2\b\b\n\b\f\b\u00d5\t\b\u0001\b\u0001\b\u0001"+
		"\b\u0005\b\u00da\b\b\n\b\f\b\u00dd\t\b\u0001\b\u0005\b\u00e0\b\b\n\b\f"+
		"\b\u00e3\t\b\u0001\b\u0001\b\u0001\b\u0005\b\u00e8\b\b\n\b\f\b\u00eb\t"+
		"\b\u0001\b\u0001\b\u0005\b\u00ef\b\b\n\b\f\b\u00f2\t\b\u0001\t\u0001\t"+
		"\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b"+
		"\u0118\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u0128"+
		"\b\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0005\f\u0134\b\f\n\f\f\f\u0137\t\f\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0001\r\u0003\r\u013e\b\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0005\u000e\u014b\b\u000e\n\u000e\f\u000e\u014e\t\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000f"+
		"\u0156\b\u000f\n\u000f\f\u000f\u0159\t\u000f\u0003\u000f\u015b\b\u000f"+
		"\u0001\u0010\u0004\u0010\u015e\b\u0010\u000b\u0010\f\u0010\u015f\u0001"+
		"\u0010\u0000\u0002\u0006\u0018\u0011\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \u0000\u0003\u0001\u0000"+
		"\u0003\u0004\u0001\u0000\u0005\u0007\u0002\u0000\u0010\u0010\u001e\u001e"+
		"\u017b\u0000\"\u0001\u0000\u0000\u0000\u0002*\u0001\u0000\u0000\u0000"+
		"\u0004v\u0001\u0000\u0000\u0000\u0006\u0098\u0001\u0000\u0000\u0000\b"+
		"\u00b5\u0001\u0000\u0000\u0000\n\u00c1\u0001\u0000\u0000\u0000\f\u00c3"+
		"\u0001\u0000\u0000\u0000\u000e\u00c9\u0001\u0000\u0000\u0000\u0010\u00cf"+
		"\u0001\u0000\u0000\u0000\u0012\u00f3\u0001\u0000\u0000\u0000\u0014\u00fa"+
		"\u0001\u0000\u0000\u0000\u0016\u0117\u0001\u0000\u0000\u0000\u0018\u0127"+
		"\u0001\u0000\u0000\u0000\u001a\u0138\u0001\u0000\u0000\u0000\u001c\u0143"+
		"\u0001\u0000\u0000\u0000\u001e\u015a\u0001\u0000\u0000\u0000 \u015d\u0001"+
		"\u0000\u0000\u0000\"#\u0003\u0002\u0001\u0000#$\u0005\u0000\u0000\u0001"+
		"$\u0001\u0001\u0000\u0000\u0000%&\u0003\b\u0004\u0000&\'\u0006\u0001\uffff"+
		"\uffff\u0000\')\u0001\u0000\u0000\u0000(%\u0001\u0000\u0000\u0000),\u0001"+
		"\u0000\u0000\u0000*(\u0001\u0000\u0000\u0000*+\u0001\u0000\u0000\u0000"+
		"+-\u0001\u0000\u0000\u0000,*\u0001\u0000\u0000\u0000-1\u0006\u0001\uffff"+
		"\uffff\u0000.0\u0005\u001e\u0000\u0000/.\u0001\u0000\u0000\u000003\u0001"+
		"\u0000\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u0000"+
		"2>\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u000045\u0003\u001a\r\u0000"+
		"59\u0006\u0001\uffff\uffff\u000068\u0005\u001e\u0000\u000076\u0001\u0000"+
		"\u0000\u00008;\u0001\u0000\u0000\u000097\u0001\u0000\u0000\u00009:\u0001"+
		"\u0000\u0000\u0000:=\u0001\u0000\u0000\u0000;9\u0001\u0000\u0000\u0000"+
		"<4\u0001\u0000\u0000\u0000=@\u0001\u0000\u0000\u0000><\u0001\u0000\u0000"+
		"\u0000>?\u0001\u0000\u0000\u0000?D\u0001\u0000\u0000\u0000@>\u0001\u0000"+
		"\u0000\u0000AC\u0005\u001e\u0000\u0000BA\u0001\u0000\u0000\u0000CF\u0001"+
		"\u0000\u0000\u0000DB\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000"+
		"EG\u0001\u0000\u0000\u0000FD\u0001\u0000\u0000\u0000GM\u0006\u0001\uffff"+
		"\uffff\u0000HI\u0003\u0004\u0002\u0000IJ\u0006\u0001\uffff\uffff\u0000"+
		"JL\u0001\u0000\u0000\u0000KH\u0001\u0000\u0000\u0000LO\u0001\u0000\u0000"+
		"\u0000MK\u0001\u0000\u0000\u0000MN\u0001\u0000\u0000\u0000NP\u0001\u0000"+
		"\u0000\u0000OM\u0001\u0000\u0000\u0000PQ\u0006\u0001\uffff\uffff\u0000"+
		"Q\u0003\u0001\u0000\u0000\u0000RS\u0003\u0006\u0003\u0000ST\u0003 \u0010"+
		"\u0000TU\u0006\u0002\uffff\uffff\u0000Uw\u0001\u0000\u0000\u0000VW\u0003"+
		"\n\u0005\u0000WX\u0003 \u0010\u0000XY\u0006\u0002\uffff\uffff\u0000Yw"+
		"\u0001\u0000\u0000\u0000Z[\u0003\f\u0006\u0000[\\\u0003 \u0010\u0000\\"+
		"]\u0006\u0002\uffff\uffff\u0000]w\u0001\u0000\u0000\u0000^_\u0003\u000e"+
		"\u0007\u0000_`\u0003 \u0010\u0000`a\u0006\u0002\uffff\uffff\u0000aw\u0001"+
		"\u0000\u0000\u0000bc\u0003\u0012\t\u0000cd\u0006\u0002\uffff\uffff\u0000"+
		"dw\u0001\u0000\u0000\u0000ef\u0003\u0016\u000b\u0000fg\u0006\u0002\uffff"+
		"\uffff\u0000gw\u0001\u0000\u0000\u0000hi\u0003\u0014\n\u0000ij\u0006\u0002"+
		"\uffff\uffff\u0000jw\u0001\u0000\u0000\u0000kl\u0003\u0010\b\u0000lm\u0006"+
		"\u0002\uffff\uffff\u0000mw\u0001\u0000\u0000\u0000no\u0005\u001f\u0000"+
		"\u0000op\u0003\u0006\u0003\u0000pq\u0003 \u0010\u0000qr\u0006\u0002\uffff"+
		"\uffff\u0000rw\u0001\u0000\u0000\u0000st\u0003 \u0010\u0000tu\u0006\u0002"+
		"\uffff\uffff\u0000uw\u0001\u0000\u0000\u0000vR\u0001\u0000\u0000\u0000"+
		"vV\u0001\u0000\u0000\u0000vZ\u0001\u0000\u0000\u0000v^\u0001\u0000\u0000"+
		"\u0000vb\u0001\u0000\u0000\u0000ve\u0001\u0000\u0000\u0000vh\u0001\u0000"+
		"\u0000\u0000vk\u0001\u0000\u0000\u0000vn\u0001\u0000\u0000\u0000vs\u0001"+
		"\u0000\u0000\u0000w\u0005\u0001\u0000\u0000\u0000xy\u0006\u0003\uffff"+
		"\uffff\u0000yz\u0005\u0001\u0000\u0000z{\u0005\u0017\u0000\u0000{|\u0005"+
		"\u0002\u0000\u0000|}\u0003\u0006\u0003\n}~\u0006\u0003\uffff\uffff\u0000"+
		"~\u0099\u0001\u0000\u0000\u0000\u007f\u0080\u0007\u0000\u0000\u0000\u0080"+
		"\u0081\u0003\u0006\u0003\t\u0081\u0082\u0006\u0003\uffff\uffff\u0000\u0082"+
		"\u0099\u0001\u0000\u0000\u0000\u0083\u0084\u0005\u0001\u0000\u0000\u0084"+
		"\u0085\u0003\u0006\u0003\u0000\u0085\u0086\u0005\u0002\u0000\u0000\u0086"+
		"\u0087\u0006\u0003\uffff\uffff\u0000\u0087\u0099\u0001\u0000\u0000\u0000"+
		"\u0088\u0089\u0005\u0018\u0000\u0000\u0089\u0099\u0006\u0003\uffff\uffff"+
		"\u0000\u008a\u008b\u0005\u0019\u0000\u0000\u008b\u0099\u0006\u0003\uffff"+
		"\uffff\u0000\u008c\u008d\u0005\"\u0000\u0000\u008d\u0099\u0006\u0003\uffff"+
		"\uffff\u0000\u008e\u008f\u0005\"\u0000\u0000\u008f\u0090\u0005\u0001\u0000"+
		"\u0000\u0090\u0091\u0005\u0002\u0000\u0000\u0091\u0099\u0006\u0003\uffff"+
		"\uffff\u0000\u0092\u0093\u0005\"\u0000\u0000\u0093\u0094\u0005\u0001\u0000"+
		"\u0000\u0094\u0095\u0003\u001e\u000f\u0000\u0095\u0096\u0005\u0002\u0000"+
		"\u0000\u0096\u0097\u0006\u0003\uffff\uffff\u0000\u0097\u0099\u0001\u0000"+
		"\u0000\u0000\u0098x\u0001\u0000\u0000\u0000\u0098\u007f\u0001\u0000\u0000"+
		"\u0000\u0098\u0083\u0001\u0000\u0000\u0000\u0098\u0088\u0001\u0000\u0000"+
		"\u0000\u0098\u008a\u0001\u0000\u0000\u0000\u0098\u008c\u0001\u0000\u0000"+
		"\u0000\u0098\u008e\u0001\u0000\u0000\u0000\u0098\u0092\u0001\u0000\u0000"+
		"\u0000\u0099\u00a6\u0001\u0000\u0000\u0000\u009a\u009b\n\u0007\u0000\u0000"+
		"\u009b\u009c\u0007\u0001\u0000\u0000\u009c\u009d\u0003\u0006\u0003\b\u009d"+
		"\u009e\u0006\u0003\uffff\uffff\u0000\u009e\u00a5\u0001\u0000\u0000\u0000"+
		"\u009f\u00a0\n\u0006\u0000\u0000\u00a0\u00a1\u0007\u0000\u0000\u0000\u00a1"+
		"\u00a2\u0003\u0006\u0003\u0007\u00a2\u00a3\u0006\u0003\uffff\uffff\u0000"+
		"\u00a3\u00a5\u0001\u0000\u0000\u0000\u00a4\u009a\u0001\u0000\u0000\u0000"+
		"\u00a4\u009f\u0001\u0000\u0000\u0000\u00a5\u00a8\u0001\u0000\u0000\u0000"+
		"\u00a6\u00a4\u0001\u0000\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000"+
		"\u00a7\u0007\u0001\u0000\u0000\u0000\u00a8\u00a6\u0001\u0000\u0000\u0000"+
		"\u00a9\u00aa\u0005\u0017\u0000\u0000\u00aa\u00ab\u0005\"\u0000\u0000\u00ab"+
		"\u00ac\u0003 \u0010\u0000\u00ac\u00ad\u0006\u0004\uffff\uffff\u0000\u00ad"+
		"\u00b6\u0001\u0000\u0000\u0000\u00ae\u00af\u0005\u0017\u0000\u0000\u00af"+
		"\u00b0\u0005\"\u0000\u0000\u00b0\u00b1\u0005\b\u0000\u0000\u00b1\u00b2"+
		"\u0003\u0006\u0003\u0000\u00b2\u00b3\u0003 \u0010\u0000\u00b3\u00b4\u0006"+
		"\u0004\uffff\uffff\u0000\u00b4\u00b6\u0001\u0000\u0000\u0000\u00b5\u00a9"+
		"\u0001\u0000\u0000\u0000\u00b5\u00ae\u0001\u0000\u0000\u0000\u00b6\t\u0001"+
		"\u0000\u0000\u0000\u00b7\u00b8\u0005\"\u0000\u0000\u00b8\u00b9\u0005\b"+
		"\u0000\u0000\u00b9\u00ba\u0003\u0006\u0003\u0000\u00ba\u00bb\u0006\u0005"+
		"\uffff\uffff\u0000\u00bb\u00c2\u0001\u0000\u0000\u0000\u00bc\u00bd\u0005"+
		"\"\u0000\u0000\u00bd\u00be\u0005\t\u0000\u0000\u00be\u00bf\u0003\u0006"+
		"\u0003\u0000\u00bf\u00c0\u0006\u0005\uffff\uffff\u0000\u00c0\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c1\u00b7\u0001\u0000\u0000\u0000\u00c1\u00bc\u0001"+
		"\u0000\u0000\u0000\u00c2\u000b\u0001\u0000\u0000\u0000\u00c3\u00c4\u0005"+
		"\n\u0000\u0000\u00c4\u00c5\u0005\u0001\u0000\u0000\u00c5\u00c6\u0003\u0006"+
		"\u0003\u0000\u00c6\u00c7\u0005\u0002\u0000\u0000\u00c7\u00c8\u0006\u0006"+
		"\uffff\uffff\u0000\u00c8\r\u0001\u0000\u0000\u0000\u00c9\u00ca\u0005\u000b"+
		"\u0000\u0000\u00ca\u00cb\u0005\u0001\u0000\u0000\u00cb\u00cc\u0005\"\u0000"+
		"\u0000\u00cc\u00cd\u0005\u0002\u0000\u0000\u00cd\u00ce\u0006\u0007\uffff"+
		"\uffff\u0000\u00ce\u000f\u0001\u0000\u0000\u0000\u00cf\u00d3\u0005\f\u0000"+
		"\u0000\u00d0\u00d2\u0005\u001e\u0000\u0000\u00d1\u00d0\u0001\u0000\u0000"+
		"\u0000\u00d2\u00d5\u0001\u0000\u0000\u0000\u00d3\u00d1\u0001\u0000\u0000"+
		"\u0000\u00d3\u00d4\u0001\u0000\u0000\u0000\u00d4\u00db\u0001\u0000\u0000"+
		"\u0000\u00d5\u00d3\u0001\u0000\u0000\u0000\u00d6\u00d7\u0003\b\u0004\u0000"+
		"\u00d7\u00d8\u0006\b\uffff\uffff\u0000\u00d8\u00da\u0001\u0000\u0000\u0000"+
		"\u00d9\u00d6\u0001\u0000\u0000\u0000\u00da\u00dd\u0001\u0000\u0000\u0000"+
		"\u00db\u00d9\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000"+
		"\u00dc\u00e1\u0001\u0000\u0000\u0000\u00dd\u00db\u0001\u0000\u0000\u0000"+
		"\u00de\u00e0\u0005\u001e\u0000\u0000\u00df\u00de\u0001\u0000\u0000\u0000"+
		"\u00e0\u00e3\u0001\u0000\u0000\u0000\u00e1\u00df\u0001\u0000\u0000\u0000"+
		"\u00e1\u00e2\u0001\u0000\u0000\u0000\u00e2\u00e9\u0001\u0000\u0000\u0000"+
		"\u00e3\u00e1\u0001\u0000\u0000\u0000\u00e4\u00e5\u0003\u0004\u0002\u0000"+
		"\u00e5\u00e6\u0006\b\uffff\uffff\u0000\u00e6\u00e8\u0001\u0000\u0000\u0000"+
		"\u00e7\u00e4\u0001\u0000\u0000\u0000\u00e8\u00eb\u0001\u0000\u0000\u0000"+
		"\u00e9\u00e7\u0001\u0000\u0000\u0000\u00e9\u00ea\u0001\u0000\u0000\u0000"+
		"\u00ea\u00ec\u0001\u0000\u0000\u0000\u00eb\u00e9\u0001\u0000\u0000\u0000"+
		"\u00ec\u00f0\u0005\r\u0000\u0000\u00ed\u00ef\u0005\u001e\u0000\u0000\u00ee"+
		"\u00ed\u0001\u0000\u0000\u0000\u00ef\u00f2\u0001\u0000\u0000\u0000\u00f0"+
		"\u00ee\u0001\u0000\u0000\u0000\u00f0\u00f1\u0001\u0000\u0000\u0000\u00f1"+
		"\u0011\u0001\u0000\u0000\u0000\u00f2\u00f0\u0001\u0000\u0000\u0000\u00f3"+
		"\u00f4\u0005\u000e\u0000\u0000\u00f4\u00f5\u0005\u0001\u0000\u0000\u00f5"+
		"\u00f6\u0003\u0018\f\u0000\u00f6\u00f7\u0005\u0002\u0000\u0000\u00f7\u00f8"+
		"\u0003\u0004\u0002\u0000\u00f8\u00f9\u0006\t\uffff\uffff\u0000\u00f9\u0013"+
		"\u0001\u0000\u0000\u0000\u00fa\u00fb\u0005\u000f\u0000\u0000\u00fb\u00fc"+
		"\u0005\u0001\u0000\u0000\u00fc\u00fd\u0003\n\u0005\u0000\u00fd\u00fe\u0005"+
		"\u0010\u0000\u0000\u00fe\u00ff\u0003\u0018\f\u0000\u00ff\u0100\u0005\u0010"+
		"\u0000\u0000\u0100\u0101\u0003\n\u0005\u0000\u0101\u0102\u0005\u0002\u0000"+
		"\u0000\u0102\u0103\u0003\u0004\u0002\u0000\u0103\u0104\u0006\n\uffff\uffff"+
		"\u0000\u0104\u0015\u0001\u0000\u0000\u0000\u0105\u0106\u0005\u0011\u0000"+
		"\u0000\u0106\u0107\u0005\u0001\u0000\u0000\u0107\u0108\u0003\u0018\f\u0000"+
		"\u0108\u0109\u0005\u0002\u0000\u0000\u0109\u010a\u0005\u0012\u0000\u0000"+
		"\u010a\u010b\u0003\u0004\u0002\u0000\u010b\u010c\u0005\u0013\u0000\u0000"+
		"\u010c\u010d\u0003\u0004\u0002\u0000\u010d\u010e\u0006\u000b\uffff\uffff"+
		"\u0000\u010e\u0118\u0001\u0000\u0000\u0000\u010f\u0110\u0005\u0011\u0000"+
		"\u0000\u0110\u0111\u0005\u0001\u0000\u0000\u0111\u0112\u0003\u0018\f\u0000"+
		"\u0112\u0113\u0005\u0002\u0000\u0000\u0113\u0114\u0005\u0012\u0000\u0000"+
		"\u0114\u0115\u0003\u0004\u0002\u0000\u0115\u0116\u0006\u000b\uffff\uffff"+
		"\u0000\u0116\u0118\u0001\u0000\u0000\u0000\u0117\u0105\u0001\u0000\u0000"+
		"\u0000\u0117\u010f\u0001\u0000\u0000\u0000\u0118\u0017\u0001\u0000\u0000"+
		"\u0000\u0119\u0128\u0006\f\uffff\uffff\u0000\u011a\u011b\u0003\u0006\u0003"+
		"\u0000\u011b\u011c\u0005\u001a\u0000\u0000\u011c\u011d\u0003\u0006\u0003"+
		"\u0000\u011d\u011e\u0006\f\uffff\uffff\u0000\u011e\u0128\u0001\u0000\u0000"+
		"\u0000\u011f\u0120\u0005\u001d\u0000\u0000\u0120\u0121\u0003\u0018\f\u0005"+
		"\u0121\u0122\u0006\f\uffff\uffff\u0000\u0122\u0128\u0001\u0000\u0000\u0000"+
		"\u0123\u0124\u0005\u0014\u0000\u0000\u0124\u0128\u0006\f\uffff\uffff\u0000"+
		"\u0125\u0126\u0005\u0015\u0000\u0000\u0126\u0128\u0006\f\uffff\uffff\u0000"+
		"\u0127\u0119\u0001\u0000\u0000\u0000\u0127\u011a\u0001\u0000\u0000\u0000"+
		"\u0127\u011f\u0001\u0000\u0000\u0000\u0127\u0123\u0001\u0000\u0000\u0000"+
		"\u0127\u0125\u0001\u0000\u0000\u0000\u0128\u0135\u0001\u0000\u0000\u0000"+
		"\u0129\u012a\n\u0004\u0000\u0000\u012a\u012b\u0005\u001b\u0000\u0000\u012b"+
		"\u012c\u0003\u0018\f\u0005\u012c\u012d\u0006\f\uffff\uffff\u0000\u012d"+
		"\u0134\u0001\u0000\u0000\u0000\u012e\u012f\n\u0003\u0000\u0000\u012f\u0130"+
		"\u0005\u001c\u0000\u0000\u0130\u0131\u0003\u0018\f\u0004\u0131\u0132\u0006"+
		"\f\uffff\uffff\u0000\u0132\u0134\u0001\u0000\u0000\u0000\u0133\u0129\u0001"+
		"\u0000\u0000\u0000\u0133\u012e\u0001\u0000\u0000\u0000\u0134\u0137\u0001"+
		"\u0000\u0000\u0000\u0135\u0133\u0001\u0000\u0000\u0000\u0135\u0136\u0001"+
		"\u0000\u0000\u0000\u0136\u0019\u0001\u0000\u0000\u0000\u0137\u0135\u0001"+
		"\u0000\u0000\u0000\u0138\u0139\u0005\u0017\u0000\u0000\u0139\u013a\u0005"+
		"\"\u0000\u0000\u013a\u013b\u0006\r\uffff\uffff\u0000\u013b\u013d\u0005"+
		"\u0001\u0000\u0000\u013c\u013e\u0003\u001c\u000e\u0000\u013d\u013c\u0001"+
		"\u0000\u0000\u0000\u013d\u013e\u0001\u0000\u0000\u0000\u013e\u013f\u0001"+
		"\u0000\u0000\u0000\u013f\u0140\u0005\u0002\u0000\u0000\u0140\u0141\u0003"+
		"\u0004\u0002\u0000\u0141\u0142\u0006\r\uffff\uffff\u0000\u0142\u001b\u0001"+
		"\u0000\u0000\u0000\u0143\u0144\u0005\u0017\u0000\u0000\u0144\u0145\u0005"+
		"\"\u0000\u0000\u0145\u014c\u0006\u000e\uffff\uffff\u0000\u0146\u0147\u0005"+
		"\u0016\u0000\u0000\u0147\u0148\u0005\u0017\u0000\u0000\u0148\u0149\u0005"+
		"\"\u0000\u0000\u0149\u014b\u0006\u000e\uffff\uffff\u0000\u014a\u0146\u0001"+
		"\u0000\u0000\u0000\u014b\u014e\u0001\u0000\u0000\u0000\u014c\u014a\u0001"+
		"\u0000\u0000\u0000\u014c\u014d\u0001\u0000\u0000\u0000\u014d\u001d\u0001"+
		"\u0000\u0000\u0000\u014e\u014c\u0001\u0000\u0000\u0000\u014f\u0150\u0003"+
		"\u0006\u0003\u0000\u0150\u0157\u0006\u000f\uffff\uffff\u0000\u0151\u0152"+
		"\u0005\u0016\u0000\u0000\u0152\u0153\u0003\u0006\u0003\u0000\u0153\u0154"+
		"\u0006\u000f\uffff\uffff\u0000\u0154\u0156\u0001\u0000\u0000\u0000\u0155"+
		"\u0151\u0001\u0000\u0000\u0000\u0156\u0159\u0001\u0000\u0000\u0000\u0157"+
		"\u0155\u0001\u0000\u0000\u0000\u0157\u0158\u0001\u0000\u0000\u0000\u0158"+
		"\u015b\u0001\u0000\u0000\u0000\u0159\u0157\u0001\u0000\u0000\u0000\u015a"+
		"\u014f\u0001\u0000\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b"+
		"\u001f\u0001\u0000\u0000\u0000\u015c\u015e\u0007\u0002\u0000\u0000\u015d"+
		"\u015c\u0001\u0000\u0000\u0000\u015e\u015f\u0001\u0000\u0000\u0000\u015f"+
		"\u015d\u0001\u0000\u0000\u0000\u015f\u0160\u0001\u0000\u0000\u0000\u0160"+
		"!\u0001\u0000\u0000\u0000\u001a*19>DMv\u0098\u00a4\u00a6\u00b5\u00c1\u00d3"+
		"\u00db\u00e1\u00e9\u00f0\u0117\u0127\u0133\u0135\u013d\u014c\u0157\u015a"+
		"\u015f";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}