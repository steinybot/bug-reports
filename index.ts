import {Project, ScriptKind, SyntaxKind} from "ts-morph";

const project = new Project({});

// This works.
//const className = "Thing"
// This doesn't work.
const className = "Image"

const ts = project.createSourceFile("test.d.ts",
    `
    declare class ${className} {}
    `, { scriptKind: ScriptKind.TS })
const file = project.createSourceFile("test.js",
    `
    class ${className} {}
    ${className}.foo = 'bar'
    `, { scriptKind: ScriptKind.JS })

const statement = file.getStatementByKind(SyntaxKind.ExpressionStatement)
if (statement) {
    const binExp = statement.getChildAtIndexIfKindOrThrow(0, SyntaxKind.BinaryExpression)
    const propAccessExp = binExp.getChildAtIndexIfKindOrThrow(0, SyntaxKind.PropertyAccessExpression)
    const imageId = propAccessExp.getChildAtIndexIfKindOrThrow(0, SyntaxKind.Identifier)
    console.log(imageId.getType().getText())
}
