def compute(f: (Double, Double) => Double, e1: TinyExpr, e2: TinyExpr): Double =
      f(evaluate(e1), evaluate(e2))

    e match
      case Number(value) => value
      case Add(e1, e2) => compute((i1, i2) => (i1 + i2), e1, e2 )
      case Minus(e1, e2) => compute((i1, i2) => (i1 - i2), e1, e2 )
      case Mul(e1, e2) => compute((i1, i2) => (i1 * i2), e1, e2 )
      case Neg(e) => - evaluate(e)

// this abstraction does nothing, inlining would be better

0 - evaluate(e)
// => - evaluate(e)

(-1) * evaluate(e)
// => - evaluate(e)

(1.0)*evaluate(e)
// => evaluate(e)

(-1.0)*evaluate(e)
// => - evaluate(e)

f"+ ${toPolish(e1)} ${toPolish(e2)}"
// this could be s-interpolated, since there are no f-specific patterns: %d, %4, %2.2f, %f

"Add(" + show(e1) + "," + show(e2) + ")"
// => s"Add(${show(e1)},${show(e2)})"

def toPolish(e: TinyExpr): String =
    val string = e match
      case Number(value) => value.toString()
      case Add(e1, e2) => "+ " + toPolish(e1) + " " + toPolish(e2)
      case Minus(e1, e2) => "- " + toPolish(e1)  + " " + toPolish(e2)
      case Mul(e1, e2) => "* " + toPolish(e1) + " " + toPolish(e2)
      case Neg(e) => "-- " + toPolish(e)
    string
// this should be covered by a rule from boids, but double check


if evaluate(e1)!= DivByZero && evaluate(e2)!= DivByZero
then Ok(evaluate(e1).get + evaluate(e2).get)
else DivByZero
// try using pattern-matching
// => (evaluate(e1), evaluate(e2)) match ...

evaluate(e1) match
          case DivByZero => DivByZero
          case Ok(v1) => evaluate(e2) match
            case DivByZero => DivByZero
            case Ok(v2) => Ok(v1 + v2)
// merge the two matches
// => (evaluate(e1), evaluate(e2)) match ...


val (n, d) = (evaluate(e1), evaluate(e2))
        (n, d) match
          case ((DivByZero,_) | (_, DivByZero))=> DivByZero
          case _ => Ok(n.get - d.get)
        }
// this should also be inlined

(n, d) match
          case ((DivByZero,_) | (_, DivByZero))=> DivByZero
          case _ => Ok(n.get - d.get)
// => (n, d) match case Ok(_), Ok(_) => ... case _ => ...

val e_eval = evaluate(e)
if e_eval == DivByZero then DivByZero
else Ok(-evaluate(e).get)
// => rewrite to a match

val e2_eval = evaluate(e2)
if e2_eval == DivByZero then DivByZero
else if evaluate(e2).get == 0.0 then DivByZero
else eval_with_op(_/_)(e1, e2)
// rewrite to a match (maybe with a guard for the seconf check

if evaluate(e1) == DivByZero || evaluate(e2) == DivByZero then DivByZero else Ok(evaluate(e1).get + evaluate(e2).get)
// rewrite to a match

try (or Try)
// don't use try

 (evaluate(e1), evaluate(e2)) match
        case (Ok(e1), Ok(e2)) => Ok(e1 + e2)
        case (_, DivByZero) => DivByZero
        case (DivByZero, _) => DivByZero
        case (_, UndefinedVar(name)) => UndefinedVar(name)
        case (UndefinedVar(name), _) => UndefinedVar(name)
// => ... match case (Ok(e1), Ok(e2)) => ... case (Ok(e1), e2) => e2 case (e1, _) => e1

evaluate(e1) match
      case UndefinedVar(name)=> UndefinedVar(name)
      case DivByZero=> DivByZero
      case Ok(v1) => evaluate(e2) match
        case UndefinedVar(name)=> UndefinedVar(name)
        case DivByZero=> DivByZero
        case Ok(v2) => Ok(evaluate(e1).get + evaluate(e2).get)
// merge into one match

((a, b) => {
...
})
// => { (a, b) => ... }

