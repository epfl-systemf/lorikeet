allBoids.mapBoid((x:Boid) => tickBoid(x,allBoids,physics) )
// can use _ here

Vector2(1f, 0f)
// Use Vector2.Unit*

new Vector2(x) or new Vector2(x, y)
// use apply

.+ or .- or ./ etc
// don't write .operator, just operator wiht spaces

?.length == 0
// use isEmpty

val potentialVelocityNorm = potentialVelocity.norm

val unitaryVelocity = {
  if potentialVelocityNorm == 0 then Vector2.Zero else potentialVelocity/potentialVelocity.norm
}
// use normalized (norm is a val, so no recomputation)

val speed = math.sqrt(candidateVel.x * candidateVel.x + candidateVel.y * candidateVel.y).toFloat
// use norm

def step(seq: BoidSequence): BoidSequence = seq match
    case cs214.BoidNil() => cs214.BoidNil()
    case cs214.BoidCons(boid, tail) =>
      val updated = tickBoid(boid, allBoids, physics)
      cs214.BoidCons(updated, step(tail))

  step(allBoids)
//use seq.mapBoid(...)

// ** basically for any function that we expose, check if the students aren't redefining it

((velocity, boid) => velocity + boid.velocity)
// _ + _.velocity (double check)

??? == 0.0f
// you shouldn't usually use exact comparison on floating point numbers (double check)

.foldLeftVector2(Vector2.Zero)((position, boid) => {
      val direction = (thisBoid.position - boid.position).normalized
      val distance = thisBoid.position.distanceTo(boid.position)
      val intensity = if distance == 0.0f then 0.0f else 1.0f / distance
      position + direction * intensity
    });
// acc unused then just added -> use .mapVector2 + .sum

boidsWithinPerceptionRadius
    .foldLeftVector2(Vector2.Zero)((velocity, boid) => velocity + boid.velocity)
// almost same as above
// also with foldRight

val count = boidsWithinPerceptionRadius.length
  if count==0 then Vector2.Zero
// use isEmpty

val z = Vector2.Zero
  if p.x < limits.xmin then Vector2.UnitRight
  else if p.x > limits.xmax then Vector2.UnitLeft
  else if p.y < limits.ymin then Vector2.UnitDown
  else if p.y > limits.ymax then Vector2.UnitUp
  else z
// z declared and used once

thisBoid.position.distanceTo(b.position) != 0)
// this is basically trying to do `thisBoid != b` (using distance seem like it could give false positives)

var force: Vector2 = Vector2.Zero
  if thisBoid.position.x < limits.xmin then
    force+=Vector2(1,0)
  if thisBoid.position.x > limits.xmax then
    force+=Vector2(-1,0)
  if thisBoid.position.y > limits.ymax then
    force+=Vector2(0,-1)
  if thisBoid.position.y < limits.ymin then
    force +=Vector2(0,1)

  force
// maybe we can rewrite this var usage pattern

(b.position != thisBoid.position || b.velocity != thisBoid.velocity)
// use == on Boid

// do not use for comprehensions

(b.position - thisBoid.position).norm
// use distanceTo

def helper(rem: BoidSequence, acc: BoidSequence): BoidSequence = rem match
    case cs214.BoidNil() => acc
    case cs214.BoidCons(candidate, rest) =>
      val newAcc =
        if (candidate ne thisBoid) then
          val dx = candidate.position.x - thisBoid.position.x
          val dy = candidate.position.y - thisBoid.position.y
          val d2 = dx*dx + dy*dy
          if d2 < radius*radius then cs214.BoidCons(candidate, acc) else acc
        else acc
      helper(rest, newAcc)

  helper(boids, cs214.BoidNil())
// maybe we can rewrite this to a foldLeft

